package com.jujodevs.chirp.common.service.jwt

import com.jujodevs.chirp.common.domain.type.UserId

interface JwtService {
    val refreshTokenValidityMs: Long
    fun generateAccessToken(userId: UserId): String
    fun generateRefreshToken(userId: UserId): String
    fun validateAccessToken(token: String): Boolean
    fun validateRefreshToken(token: String): Boolean
    fun getUserIdFromToken(token: String): UserId
}