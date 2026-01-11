package com.jujodevs.chirp.common.domain.exception

class InvalidTokenException(
    override val message: String?
): RuntimeException(message ?: "Invalid token")