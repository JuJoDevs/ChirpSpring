package com.jujodevs.chirp.chat.domain.event

import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.UserId

data class ChatParticipantLeftEvent(
    val chatId: ChatId,
    val userIds: UserId,
)
