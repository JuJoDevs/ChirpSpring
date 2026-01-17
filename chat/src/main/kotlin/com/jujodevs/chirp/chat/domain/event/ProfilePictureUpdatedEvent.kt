package com.jujodevs.chirp.chat.domain.event

import com.jujodevs.chirp.common.domain.type.UserId

data class ProfilePictureUpdatedEvent(
    val userId: UserId,
    val newUrl: String?,
)
