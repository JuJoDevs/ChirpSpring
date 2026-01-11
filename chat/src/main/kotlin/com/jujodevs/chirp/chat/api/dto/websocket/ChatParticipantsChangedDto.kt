package com.jujodevs.chirp.chat.api.dto.websocket

import com.jujodevs.chirp.common.domain.type.ChatId

data class ChatParticipantsChangedDto(
    val chatId: ChatId,
)
