package com.jujodevs.chirp.user.api.mappers

import com.jujodevs.chirp.user.api.dto.AuthenticateUserDto
import com.jujodevs.chirp.user.api.dto.UserDto
import com.jujodevs.chirp.user.domain.model.AuthenticateUser
import com.jujodevs.chirp.user.domain.model.User

fun AuthenticateUser.toAuthenticateUserDto(): AuthenticateUserDto {
    return AuthenticateUserDto(
        user = user.toUserDto(),
        accessToken = accessToken,
        refreshToken = refreshToken,
    )
}

fun User.toUserDto(): UserDto {
    return UserDto(
        id = id,
        email = email,
        username = username,
        hasVerifiedEmail = hasVerifiedEmail,
    )
}
