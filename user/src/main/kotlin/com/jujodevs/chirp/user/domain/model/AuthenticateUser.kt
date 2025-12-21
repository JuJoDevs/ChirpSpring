package com.jujodevs.chirp.user.domain.model

data class AuthenticateUser(
    val user: User,
    val accessToken: String,
    val refreshToken: String,
)
