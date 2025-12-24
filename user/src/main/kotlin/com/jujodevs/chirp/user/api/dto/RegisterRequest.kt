package com.jujodevs.chirp.user.api.dto

import com.jujodevs.chirp.user.api.annotation.ValidPassword
import jakarta.validation.constraints.Email
import org.hibernate.validator.constraints.Length

private const val EMAIL_VALIDATION = "Must be a valid email address"
private const val USERNAME_VALIDATION = "Please length must be between 3 and 20 characters"


data class RegisterRequest(
    @field:Email(message = EMAIL_VALIDATION)
    val email: String,
    @field:Length(min = 3, max = 20, message = USERNAME_VALIDATION)
    val username: String,
    @field:ValidPassword
    val password: String,
)
