package com.jujodevs.chirp.user.domain.model

import com.jujodevs.chirp.common.domain.type.UserId

data class User(
    val id: UserId,
    val username: String,
    val email: String,
    val hasVerifiedEmail: Boolean,
)
