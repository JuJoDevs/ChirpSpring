package com.jujodevs.chirp.user.infra.database.mappers

import com.jujodevs.chirp.user.domain.model.User
import com.jujodevs.chirp.user.infra.database.entities.UserEntity

fun UserEntity.toUser(): User {
    return User(
        id = id!!,
        username = username,
        email = email,
        hasVerifiedEmail = hasVerifiedEmail,
    )
}
