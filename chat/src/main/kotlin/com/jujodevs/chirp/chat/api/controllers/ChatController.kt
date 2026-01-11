package com.jujodevs.chirp.chat.api.controllers

import com.jujodevs.chirp.chat.api.dto.AddParticipantToChatDto
import com.jujodevs.chirp.chat.api.dto.ChatDto
import com.jujodevs.chirp.chat.api.dto.ChatMessageDto
import com.jujodevs.chirp.chat.api.dto.CreateChatRequest
import com.jujodevs.chirp.chat.api.mappers.toChatDto
import com.jujodevs.chirp.chat.api.mappers.toChatMessageDto
import com.jujodevs.chirp.chat.infra.service.ChatMessageService
import com.jujodevs.chirp.chat.infra.service.ChatService
import com.jujodevs.chirp.common.api.util.requestUserId
import com.jujodevs.chirp.common.domain.type.ChatId
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import java.time.Instant

@RestController
@RequestMapping("/api/chat")
class ChatController(
    private val chatService: ChatService,
) {
    companion object {
        private const val DEFAULT_PAGE_SIZE = 20
    }

    @GetMapping("/{chatId}/messages")
    fun getMessagesForChat(
        @PathVariable("chatId") chatId: ChatId,
        @RequestParam(value = "before", required = false) before: Instant? = null,
        @RequestParam(value = "pageSize", required = false) pageSize: Int = DEFAULT_PAGE_SIZE,
    ): List<ChatMessageDto> {
        return chatService.getChatMessages(
            chatId = chatId,
            before = before,
            pageSize = pageSize
        )
    }

    @GetMapping("/{chatId}")
    fun getChat(
        @PathVariable("chatId") chatId: ChatId,
    ): ChatDto {
        return chatService.getChatById(
            chatId = chatId,
            userId = requestUserId
        )?.toChatDto() ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    }

    @GetMapping
    fun getChatForUser(): List<ChatDto> {
        return chatService.findChatsByUser(
            userId = requestUserId
        ).map { it.toChatDto() }
    }

    @PostMapping
    fun createChat(
        @Valid @RequestBody body: CreateChatRequest
    ): ChatDto {
        return chatService.createChat(
            creatorId = requestUserId,
            otherUserIds = body.otherUserIds.toSet(),
        ).toChatDto()
    }

    @PostMapping("/{chatId}/add")
    fun addChatParticipants(
        @PathVariable chatId: ChatId,
        @Valid @RequestBody body: AddParticipantToChatDto
    ): ChatDto {
        return chatService.addParticipantsToChat(
            requestUserId = requestUserId,
            chatId = chatId,
            userIds = body.userIds.toSet()
        ).toChatDto()
    }

    @DeleteMapping("/{chatId}/leave")
    fun leaveChat(
        @PathVariable chatId: ChatId,
    ) {
        chatService.removeParticipantsFromChat(
            chatId = chatId,
            userId = requestUserId,
        )
    }
}