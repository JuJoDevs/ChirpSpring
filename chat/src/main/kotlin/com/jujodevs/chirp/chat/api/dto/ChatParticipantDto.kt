package com.jujodevs.chirp.chat.api.dto

import com.jujodevs.chirp.common.domain.type.ChatId

data class ChatParticipantDto(
    val userId: ChatId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?,
)
