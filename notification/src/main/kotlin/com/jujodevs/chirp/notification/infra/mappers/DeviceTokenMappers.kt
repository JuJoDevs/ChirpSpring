package com.jujodevs.chirp.notification.infra.mappers

import com.jujodevs.chirp.notification.domain.model.DeviceToken
import com.jujodevs.chirp.notification.infra.database.DeviceTokenEntity

fun DeviceTokenEntity.toDeviceToken(): DeviceToken {
    return DeviceToken(
        id = id,
        userId = userId,
        token = token,
        platform = platform.toPlatform(),
        createdAt = createdAt,
    )
}
