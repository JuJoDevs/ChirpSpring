package com.jujodevs.chirp.user.service.auth

import com.jujodevs.chirp.user.domain.exception.UserAlreadyExistsException
import com.jujodevs.chirp.user.domain.model.User
import com.jujodevs.chirp.user.infra.database.entities.UserEntity
import com.jujodevs.chirp.user.infra.database.mappers.toUser
import com.jujodevs.chirp.user.infra.database.repositories.UserRepository
import com.jujodevs.chirp.user.infra.security.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class DefaultAuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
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
}