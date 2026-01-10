package com.jujodevs.chirp.chat.domain.exception

import com.jujodevs.chirp.common.domain.type.UserId

class ChatParticipantNotFoundException(
    private val id: UserId
): RuntimeException(
    "The chat participant with the ID $id was not found"
)
