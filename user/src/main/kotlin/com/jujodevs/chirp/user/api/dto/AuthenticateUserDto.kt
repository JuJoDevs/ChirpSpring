package com.jujodevs.chirp.user.api.dto

data class AuthenticateUserDto(
    val user: UserDto,
    val accessToken: String,
    val refreshToken: String,
)