package com.jujodevs.chirp.user.service.passwordreset

import com.jujodevs.chirp.common.domain.events.user.UserEvent
import com.jujodevs.chirp.user.domain.exception.InvalidCredentialsException
import com.jujodevs.chirp.common.domain.exception.InvalidTokenException
import com.jujodevs.chirp.user.domain.exception.SamePasswordException
import com.jujodevs.chirp.user.domain.exception.UserNotFoundException
import com.jujodevs.chirp.common.domain.type.UserId
import com.jujodevs.chirp.common.infra.message_queue.EventPublisher
import com.jujodevs.chirp.user.infra.database.entities.PasswordResetTokenEntity
import com.jujodevs.chirp.user.infra.database.repositories.RefreshTokenRepository
import com.jujodevs.chirp.user.infra.database.repositories.ResetPasswordTokenRepository
import com.jujodevs.chirp.user.infra.database.repositories.UserRepository
import com.jujodevs.chirp.user.infra.security.PasswordEncoder
import org.springframework.beans.factory.annotation.Value
import org.springframework.data.repository.findByIdOrNull
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant
import java.time.temporal.ChronoUnit

private const val INVALID_EMAIL_TOKEN_MESSAGE = "Email verification token is invalid"
private const val USED_EMAIL_TOKEN_MESSAGE = "Email verification token is already used"
private const val EXPIRED_EMAIL_TOKEN_MESSAGE = "Email verification token has already expired"

@Service
class DefaultPasswordResetService(
    private val userRepository: UserRepository,
    private val resetPasswordTokenRepository: ResetPasswordTokenRepository,
    private val passwordEncoder: PasswordEncoder,
    private val refreshTokenRepository: RefreshTokenRepository,
    @param:Value($$"${chirp.email.reset-password.expiry-minutes}") private val expiryMinutes: Long,
    private val eventPublisher: EventPublisher,
): PasswordResetService {
    @Transactional
    override fun requestPasswordReset(email: String) {
        val user = userRepository.findByEmail(email) ?: return

        resetPasswordTokenRepository.invalidateActiveTokensForUser(user)

        val token = PasswordResetTokenEntity(
            user = user,
            expiresAt = Instant.now().plus(expiryMinutes, ChronoUnit.MINUTES),
        )
        resetPasswordTokenRepository.save(token)

        eventPublisher.publish(
            event = UserEvent.RequestResetPassword(
                userId = user.id!!,
                email = user.email,
                username = user.username,
                passwordResetToken = token.token,
                expiresInMinutes = expiryMinutes,
            )
        )
    }

    @Transactional
    override fun resetPasswordToken(token: String, newPassword: String) {
        val resetToken = resetPasswordTokenRepository.findByToken(token)
            ?: throw InvalidTokenException(INVALID_EMAIL_TOKEN_MESSAGE)

        if (resetToken.isUsed) throw InvalidTokenException(USED_EMAIL_TOKEN_MESSAGE)

        if (resetToken.isExpired) throw InvalidTokenException(EXPIRED_EMAIL_TOKEN_MESSAGE)

        val user = resetToken.user

        if (passwordEncoder.matches(newPassword, user.hashedPassword))
            throw SamePasswordException()
        val hashedNewPassword = passwordEncoder.encode(newPassword)
        userRepository.save(
            user.apply {
                this.hashedPassword = hashedNewPassword
            }
        )

        resetPasswordTokenRepository.save(
            resetToken.apply {
                this.usedAt = Instant.now()
            }
        )

        refreshTokenRepository.deleteByUserId(user.id!!)
    }

    @Transactional
    override fun changePassword(
        userId: UserId,
        oldPassword: String,
        newPassword: String,
    ) {
        val user = userRepository.findByIdOrNull(userId)
            ?: throw UserNotFoundException()

        if (!passwordEncoder.matches(oldPassword, user.hashedPassword))
            throw InvalidCredentialsException()

        if (oldPassword == newPassword)
            throw SamePasswordException()

        refreshTokenRepository.deleteByUserId(user.id!!)

        val hashedPassword = passwordEncoder.encode(newPassword)
        userRepository.save(
            user.apply {
                this.hashedPassword = hashedPassword
            }
        )

        refreshTokenRepository.deleteByUserId(user.id!!)
    }

    @Scheduled(cron = "0 0 3 * * *")
    override fun cleanupExpiredTokens() {
        resetPasswordTokenRepository.deleteByExpiresAtLessThan(
            now = Instant.now()
        )
    }
}