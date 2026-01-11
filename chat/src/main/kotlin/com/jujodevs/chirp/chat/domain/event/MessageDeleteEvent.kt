package com.jujodevs.chirp.chat.domain.event

import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.ChatMessageId

data class MessageDeleteEvent(
    val chatId: ChatId,
    val messageId: ChatMessageId,
)
