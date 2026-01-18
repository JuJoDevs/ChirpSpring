package com.jujodevs.chirp.notification.domain.model

data class PushNotificationSendResult(
    val success: List<DeviceToken>,
    val temporaryFailures: List<DeviceToken>,
    val permanentFailures: List<DeviceToken>,
)
