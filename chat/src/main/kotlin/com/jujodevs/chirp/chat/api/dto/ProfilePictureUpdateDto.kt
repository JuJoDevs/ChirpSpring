package com.jujodevs.chirp.chat.api.dto

import com.jujodevs.chirp.common.domain.type.UserId

data class ProfilePictureUpdateDto(
    val userId: UserId,
    val newUrl: String?,
)
