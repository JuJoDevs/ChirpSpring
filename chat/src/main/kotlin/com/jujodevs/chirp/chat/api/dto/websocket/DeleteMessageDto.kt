package com.jujodevs.chirp.chat.api.dto.websocket

import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.ChatMessageId

data class DeleteMessageDto(
    val chatId: ChatId,
    val messageId: ChatMessageId,
)
