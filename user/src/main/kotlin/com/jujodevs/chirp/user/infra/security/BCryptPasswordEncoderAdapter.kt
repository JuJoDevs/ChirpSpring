package com.jujodevs.chirp.user.infra.security

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class BCryptPasswordEncoderAdapter(
    private val bcrypt: BCryptPasswordEncoder
): PasswordEncoder {
    override fun encode(rawPassword: String): String = bcrypt.encode(rawPassword).orEmpty()

    override fun matches(rawPassword: String, hashedPassword: String): Boolean =
        bcrypt.matches(rawPassword, hashedPassword)
}