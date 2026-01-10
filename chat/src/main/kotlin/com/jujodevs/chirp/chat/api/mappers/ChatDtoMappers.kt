package com.jujodevs.chirp.chat.api.mappers

import com.jujodevs.chirp.chat.api.dto.ChatDto
import com.jujodevs.chirp.chat.api.dto.ChatMessageDto
import com.jujodevs.chirp.chat.api.dto.ChatParticipantDto
import com.jujodevs.chirp.chat.domain.models.Chat
import com.jujodevs.chirp.chat.domain.models.ChatMessage
import com.jujodevs.chirp.chat.domain.models.ChatParticipant

fun Chat.toChatDto(): ChatDto {
    return ChatDto(
        id = id,
        participants = participants.map {
            it.toChatParticipantDto()
        },
        lasActivityAt = lastActivityAt,
        lastMessage = lastMessage?.toChatMessageDto(),
        creator = creator.toChatParticipantDto(),
    )
}

fun ChatMessage.toChatMessageDto(): ChatMessageDto {
    return ChatMessageDto(
        id = id,
        chatId = chatId,
        content = content,
        createdAt = createdAt,
        senderId = sender.userId,
    )
}

fun ChatParticipant.toChatParticipantDto(): ChatParticipantDto {
    return ChatParticipantDto(
        userId = userId,
        username = username,
        email = email,
        profilePictureUrl = profilePictureUrl,
    )
}