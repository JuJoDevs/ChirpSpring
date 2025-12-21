package com.jujodevs.chirp.user.infra.security

interface PasswordEncoder {
    fun encode(rawPassword: String): String
    fun matches(rawPassword: String, hashedPassword: String): Boolean
}