package com.jujodevs.chirp.chat.domain.exception

import com.jujodevs.chirp.common.domain.type.ChatMessageId

class MessageNotFoundException(
    id: ChatMessageId,
): RuntimeException(
    "Message with ID $id not found"
)