package com.jujodevs.chirp.user.api.annotation

import jakarta.validation.Constraint
import jakarta.validation.Payload
import jakarta.validation.constraints.Pattern
import kotlin.reflect.KClass

private const val PASSWORD_VALIDATION =
    "Password must be at least 8 characters and contain at least one digit or special character"

@Constraint(validatedBy = [])
@Target(
    AnnotationTarget.FIELD,
    AnnotationTarget.VALUE_PARAMETER,
    AnnotationTarget.PROPERTY_GETTER
)
@Retention(AnnotationRetention.RUNTIME)
@Pattern(
    regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?])[^\\s]{8,}$",
    message = PASSWORD_VALIDATION,
)
annotation class ValidPassword(
    val message: String = PASSWORD_VALIDATION,
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)
