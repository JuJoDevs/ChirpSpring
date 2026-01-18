package com.jujodevs.chirp.notification.api.mappers

import com.jujodevs.chirp.notification.api.dto.DeviceTokenDto
import com.jujodevs.chirp.notification.api.dto.PlatformDto
import com.jujodevs.chirp.notification.domain.model.DeviceToken

fun DeviceToken.toDeviceTokenDto(): DeviceTokenDto {
    return DeviceTokenDto(
        userId = userId,
        token = token,
        createdAt = createdAt
    )
}

fun PlatformDto.toPlatform(): DeviceToken.Platform {
    return when(this) {
        PlatformDto.ANDROID -> DeviceToken.Platform.ANDROID
        PlatformDto.IOS -> DeviceToken.Platform.IOS
    }
}
