package com.jujodevs.chirp.chat.domain.models

import com.jujodevs.chirp.common.domain.type.UserId

data class ChatParticipant(
    val userId: UserId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?,
)
