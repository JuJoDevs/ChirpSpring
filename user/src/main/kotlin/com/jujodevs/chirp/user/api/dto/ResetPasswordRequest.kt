package com.jujodevs.chirp.user.api.dto

import com.jujodevs.chirp.user.api.annotation.ValidPassword
import jakarta.validation.constraints.NotBlank

data class ResetPasswordRequest(
    @field:NotBlank
    val token: String,
    @field:ValidPassword
    val newPassword: String,
)
