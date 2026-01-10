package com.jujodevs.chirp.chat.api.dto

import com.jujodevs.chirp.common.domain.type.UserId
import jakarta.validation.constraints.Size

data class AddParticipantToChatDto(
    @field:Size(min = 1)
    val userIds: List<UserId>,
)