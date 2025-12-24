package com.jujodevs.chirp.user.infra.database.repositories

import com.jujodevs.chirp.user.domain.model.User
import com.jujodevs.chirp.user.infra.database.entities.EmailVerificationTokenEntity
import com.jujodevs.chirp.user.infra.database.entities.PasswordResetTokenEntity
import com.jujodevs.chirp.user.infra.database.entities.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import java.time.Instant

interface ResetPasswordTokenRepository: JpaRepository<PasswordResetTokenEntity, Long> {
    fun findByToken(token: String): PasswordResetTokenEntity?
    fun deleteByExpiresAtLessThan(now: Instant)

    @Modifying
    @Query("""
        UPDATE PasswordResetTokenEntity p
        SET p.usedAt = CURRENT_TIMESTAMP
        WHERE p.user = :user
    """)
    fun invalidateActiveTokensForUser(user: UserEntity)
}