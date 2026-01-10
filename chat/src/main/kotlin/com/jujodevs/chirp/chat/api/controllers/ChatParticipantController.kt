package com.jujodevs.chirp.chat.api.controllers

import com.jujodevs.chirp.chat.api.dto.ChatParticipantDto
import com.jujodevs.chirp.chat.api.mappers.toChatParticipantDto
import com.jujodevs.chirp.chat.infra.service.ChatParticipantsService
import com.jujodevs.chirp.common.api.util.requestUserId
import jakarta.persistence.Query
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/chat/participants")
class ChatParticipantController(
    private val chatParticipantsService: ChatParticipantsService,
) {

    @GetMapping
    fun getChatParticipantByUserNameOrEmail(
        @RequestParam(required = false) query: String?,
    ): ChatParticipantDto {
        val participant = if (query == null) {
            chatParticipantsService.findChatParticipantById(requestUserId)
        } else {
            chatParticipantsService.findChatParticipantByEmailOrUsername(query)
        }

        return participant?.toChatParticipantDto()
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    }
}