package com.jujodevs.chirp.chat.api.controllers

import com.jujodevs.chirp.chat.api.dto.ChatDto
import com.jujodevs.chirp.chat.api.dto.CreateChatRequest
import com.jujodevs.chirp.chat.api.mappers.toChatDto
import com.jujodevs.chirp.chat.infra.service.ChatService
import com.jujodevs.chirp.common.api.util.requestUserId
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/chat")
class ChatController(
    private val chatService: ChatService,
) {

    @PostMapping
    fun createChat(
        @Valid @RequestBody body: CreateChatRequest
    ): ChatDto {
        return chatService.createChat(
            creatorId = requestUserId,
            otherUserIds = body.otherUserIds.toSet(),
        ).toChatDto()
    }
}