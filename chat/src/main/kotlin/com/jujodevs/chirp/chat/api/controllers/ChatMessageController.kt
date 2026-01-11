package com.jujodevs.chirp.chat.api.controllers

import com.jujodevs.chirp.chat.infra.service.ChatMessageService
import com.jujodevs.chirp.common.api.util.requestUserId
import com.jujodevs.chirp.common.domain.type.ChatMessageId
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/messages")
class ChatMessageController(
    private val chatMessageService: ChatMessageService,
) {
    @DeleteMapping("/{messageId}")
    fun deleteMessage(
        @PathVariable("messageId") messageId: ChatMessageId,
    ) {
        chatMessageService.deleteMessage(messageId, requestUserId)
    }
}