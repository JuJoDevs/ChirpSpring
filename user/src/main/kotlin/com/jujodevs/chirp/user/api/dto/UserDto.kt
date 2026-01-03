package com.jujodevs.chirp.user.api.dto

import com.jujodevs.chirp.common.domain.type.UserId

data class UserDto(
    val id: UserId,
    val email: String,
    val username: String,
    val hasVerifiedEmail: Boolean,
)
