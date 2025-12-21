package com.jujodevs.chirp.user.service.auth

import com.jujodevs.chirp.user.domain.exception.InvalidCredentialsException
import com.jujodevs.chirp.user.domain.exception.InvalidTokenException
import com.jujodevs.chirp.user.domain.exception.UserAlreadyExistsException
import com.jujodevs.chirp.user.domain.exception.UserNotFoundException
import com.jujodevs.chirp.user.domain.model.AuthenticateUser
import com.jujodevs.chirp.user.domain.model.User
import com.jujodevs.chirp.user.domain.model.UserId
import com.jujodevs.chirp.user.infra.database.entities.RefreshTokenEntity
import com.jujodevs.chirp.user.infra.database.entities.UserEntity
import com.jujodevs.chirp.user.infra.database.mappers.toUser
import com.jujodevs.chirp.user.infra.database.repositories.RefreshTokenRepository
import com.jujodevs.chirp.user.infra.database.repositories.UserRepository
import com.jujodevs.chirp.user.infra.security.PasswordEncoder
import com.jujodevs.chirp.user.infra.security.RefreshTokenHasher
import com.jujodevs.chirp.user.service.jwt.JwtService
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.security.MessageDigest
import java.time.Instant
import java.util.Base64

private const val INVALID_REFRESH_TOKEN_MESSAGE = "Invalid refresh token"
private const val HASH_ALGORITHM = "SHA-256"

@Service
class DefaultAuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val refreshTokenHasher: RefreshTokenHasher,
): AuthService {
    override fun register(email: String, username: String, password: String): User {
        val user = userRepository.findByEmailOrUsername(
            email = email.trim(),
            username = username.trim()
        )
        if (user != null) throw UserAlreadyExistsException()

        val savedUser = userRepository.save(
            UserEntity(
                email = email.trim(),
                username = username.trim(),
                hashedPassword = passwordEncoder.encode(password)
            )
        ).toUser()

        return savedUser
    }

    override fun login(
        email: String,
        password: String
    ): AuthenticateUser {
        val user = userRepository.findByEmail(email.trim())
            ?: throw InvalidCredentialsException()

        if (!passwordEncoder.matches(password, user.hashedPassword))
            throw InvalidCredentialsException()

        // TODO: Check for verified email

        return user.id?.let { userId ->
            val accessToken = jwtService.generateAccessToken(userId)
            val refreshToken = jwtService.generateRefreshToken(userId)

            storeRefreshToken(userId, refreshToken)

            AuthenticateUser(
                user = user.toUser(),
                accessToken = accessToken,
                refreshToken = refreshToken,
            )
        } ?: throw UserNotFoundException()
    }

    @Transactional
    override fun refresh(refreshToken: String): AuthenticateUser {
        if (!jwtService.validateRefreshToken(refreshToken))
            throw InvalidTokenException(message = INVALID_REFRESH_TOKEN_MESSAGE)

        val userId = jwtService.getUserIdFromToken(refreshToken)
        val user = userRepository.findByIdOrNull(userId)
            ?: throw UserNotFoundException()

        val hashed = refreshTokenHasher.hash(refreshToken)

        return user.id?.let { userId ->
            refreshTokenRepository.findByUserIdAndHashedToken(
                userId = userId,
                hashedToken = hashed
            ) ?: throw InvalidTokenException(message = INVALID_REFRESH_TOKEN_MESSAGE)

            refreshTokenRepository.deleteByUserIdAndHashedToken(
                userId = userId,
                hashedToken = hashed
            )

            val newAccessToken = jwtService.generateAccessToken(userId)
            val newRefreshToken = jwtService.generateRefreshToken(userId)

            storeRefreshToken(userId, newRefreshToken)

            AuthenticateUser(
                user = user.toUser(),
                accessToken = newAccessToken,
                refreshToken = newRefreshToken,
            )
        } ?: throw UserNotFoundException()
    }

    @Transactional
    override fun logout(refreshToken: String) {
        val userId = jwtService.getUserIdFromToken(refreshToken)
        val hashed = refreshTokenHasher.hash(refreshToken)
        refreshTokenRepository.deleteByUserIdAndHashedToken(userId, hashed)
    }

    private fun storeRefreshToken(userId: UserId, token: String) {
        val hashedToken = refreshTokenHasher.hash(token)
        val expiryMs = jwtService.refreshTokenValidityMs
        val expiresAt = Instant.now().plusMillis(expiryMs)

        refreshTokenRepository.save(
            RefreshTokenEntity(
                userId = userId,
                expiresAt = expiresAt,
                hashedToken = hashedToken,
            )
        )
    }
}