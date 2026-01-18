package com.jujodevs.chirp.notification.api.dto

import com.jujodevs.chirp.common.domain.type.UserId
import java.time.Instant

data class DeviceTokenDto(
    val userId: UserId,
    val token: String,
    val createdAt: Instant,
)
