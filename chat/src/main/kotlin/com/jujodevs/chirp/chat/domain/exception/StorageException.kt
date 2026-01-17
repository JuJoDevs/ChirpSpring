package com.jujodevs.chirp.chat.domain.exception

class StorageException(
    override val message: String? = null,
): RuntimeException(
    message ?: "Unable to store file"
)