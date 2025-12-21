package com.jujodevs.chirp.user.infra.security

interface RefreshTokenHasher {
    fun hash(token: String): String
}