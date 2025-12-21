package com.jujodevs.chirp.user.api.dto

data class LoginRequest(
    val email: String,
    val password: String,
)
