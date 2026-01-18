package com.jujodevs.chirp.notification.api.controllers

import com.jujodevs.chirp.common.api.util.requestUserId
import com.jujodevs.chirp.notification.api.dto.DeviceTokenDto
import com.jujodevs.chirp.notification.api.dto.RegisterDeviceRequest
import com.jujodevs.chirp.notification.api.mappers.toDeviceTokenDto
import com.jujodevs.chirp.notification.api.mappers.toPlatform
import com.jujodevs.chirp.notification.service.PushNotificationService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/notification")
class DeviceTokenController(
    private val pushNotificationService: PushNotificationService
) {

    @PostMapping("/register")
    fun registerDeviceToken(
        @Valid @RequestBody body: RegisterDeviceRequest
    ): DeviceTokenDto {
        return pushNotificationService.registerDevice(
            userId = requestUserId,
            token = body.token,
            platform = body.platform.toPlatform(),
        ).toDeviceTokenDto()
    }

    @DeleteMapping("/{token}")
    fun unregisterDeviceToken(
        @PathVariable("token") token: String
    ) {
        pushNotificationService.unregisterDevice(token)
    }
}