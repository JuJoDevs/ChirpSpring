package com.jujodevs.chirp.user.infra.database.repositories

import com.jujodevs.chirp.user.domain.model.UserId
import com.jujodevs.chirp.user.infra.database.entities.RefreshTokenEntity
import org.springframework.data.jpa.repository.JpaRepository

interface RefreshTokenRepository: JpaRepository<RefreshTokenEntity, Long> {
    fun findByUserIdAndHashedToken(userId: UserId, hashedToken: String): RefreshTokenEntity?
    fun deleteByUserIdAndHashedToken(userId: UserId, hashedToken: String)
    fun deleteByUserId(userId: UserId): List<RefreshTokenEntity>
}