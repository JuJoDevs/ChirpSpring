package com.jujodevs.chirp.user.service.emailverification

import com.jujodevs.chirp.common.domain.events.user.UserEvent
import com.jujodevs.chirp.common.infra.message_queue.EventPublisher
import com.jujodevs.chirp.common.domain.exception.InvalidTokenException
import com.jujodevs.chirp.user.domain.exception.UserNotFoundException
import com.jujodevs.chirp.user.domain.model.EmailVerificationToken
import com.jujodevs.chirp.user.domain.model.User
import com.jujodevs.chirp.user.infra.database.entities.EmailVerificationTokenEntity
import com.jujodevs.chirp.user.infra.database.mappers.toEmailVerificationToken
import com.jujodevs.chirp.user.infra.database.mappers.toUser
import com.jujodevs.chirp.user.infra.database.repositories.EmailVerificationTokenRepository
import com.jujodevs.chirp.user.infra.database.repositories.UserRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant
import java.time.temporal.ChronoUnit

private const val INVALID_EMAIL_TOKEN_MESSAGE = "Email verification token is invalid"
private const val USED_EMAIL_TOKEN_MESSAGE = "Email verification token is already used"
private const val EXPIRED_EMAIL_TOKEN_MESSAGE = "Email verification token has already expired"

@Service
class DefaultEmailVerificationService(
    private val emailVerificationTokenRepository: EmailVerificationTokenRepository,
    private val userRepository: UserRepository,
    @param:Value($$"${chirp.email.verification.expiry-hours}") private val expiryHours: Long,
    private val eventPublisher: EventPublisher,
): EmailVerificationService {
    @Transactional
    override fun resendVerificationEmail(email: String) {
        val token = createVerificationToken(email)

        if (token.user.hasVerifiedEmail) return

        eventPublisher.publish(
            event = UserEvent.RequestResendVerification(
                userId = token.user.id,
                email = token.user.email,
                username = token.user.username,
                verificationToken = token.token,
            )
        )
    }

    @Transactional
    override fun createVerificationToken(email: String): EmailVerificationToken {
        val userEntity =userRepository.findByEmail(email)
            ?: throw UserNotFoundException()

        emailVerificationTokenRepository.invalidateActiveTokensForUser(userEntity)

        val token = EmailVerificationTokenEntity(
            expiresAt = Instant.now().plus(expiryHours, ChronoUnit.HOURS),
            user = userEntity
        )

        return emailVerificationTokenRepository.save(token).toEmailVerificationToken()
    }

    @Transactional
    override fun verifyEmail(token: String) {
        val verificationToken = emailVerificationTokenRepository.findByToken(token)
        ?: throw InvalidTokenException(INVALID_EMAIL_TOKEN_MESSAGE)

        if (verificationToken.isUsed) throw InvalidTokenException(USED_EMAIL_TOKEN_MESSAGE)

        if (verificationToken.isExpired) throw InvalidTokenException(EXPIRED_EMAIL_TOKEN_MESSAGE)

        emailVerificationTokenRepository.save(
            verificationToken.apply {
                this.usedAt = Instant.now()
            }
        )

        userRepository.save(
            verificationToken.user.apply {
                this.hasVerifiedEmail = true
            }
        )

        eventPublisher.publish(
            event = UserEvent.Verified(
                userId = verificationToken.user.id!!,
                email = verificationToken.user.email,
                username = verificationToken.user.username
            )
        )
    }

    @Scheduled(cron = "0 0 3 * * *")
    override fun cleanupExpiredTokens() {
        emailVerificationTokenRepository.deleteByExpiresAtLessThan(
            now = Instant.now()
        )
    }
}