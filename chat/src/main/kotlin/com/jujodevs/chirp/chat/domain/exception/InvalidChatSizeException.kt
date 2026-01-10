package com.jujodevs.chirp.chat.domain.exception

class InvalidChatSizeException: RuntimeException(
    "There must be at least 2 unique participants to create"
) {
}