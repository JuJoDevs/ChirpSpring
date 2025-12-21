package com.jujodevs.chirp.user.api.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Pattern
import org.hibernate.validator.constraints.Length

private const val EMAIL_VALIDATION = "Must be a valid email address"
private const val USERNAME_VALIDATION = "Please length must be between 3 and 20 characters"
private const val PASSWORD_VALIDATION =
    "Password must be at least 8 characters and contain at least one digit or special character"

data class RegisterRequest(
    @field:Email(message = EMAIL_VALIDATION)
    val email: String,
    @field:Length(min = 3, max = 20, message = USERNAME_VALIDATION)
    val username: String,
    @field:Pattern(
        regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?])[^\\s]{8,}$",
        message = PASSWORD_VALIDATION
    )
    val password: String,
)
