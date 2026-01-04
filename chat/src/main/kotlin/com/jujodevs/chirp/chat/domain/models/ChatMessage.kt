package com.jujodevs.chirp.chat.domain.models

import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.ChatMessageId
import java.time.Instant

data class ChatMessage(
    val id: ChatMessageId,
    val chatId: ChatId,
    val sender: ChatParticipant,
    val content: String,
    val createdAt: Instant,
)
