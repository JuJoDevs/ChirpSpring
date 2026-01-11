package com.jujodevs.chirp.chat.api.dto.websocket

import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.ChatMessageId

data class SendMessageDto(
    val chatId: ChatId,
    val content: String,
    val messageId: ChatMessageId? = null,
)
