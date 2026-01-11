package com.jujodevs.chirp.chat.infra.service

import com.jujodevs.chirp.chat.api.dto.ChatMessageDto
import com.jujodevs.chirp.chat.api.mappers.toChatMessageDto
import com.jujodevs.chirp.chat.domain.event.MessageDeleteEvent
import com.jujodevs.chirp.chat.domain.exception.ChatNotFoundException
import com.jujodevs.chirp.chat.domain.exception.ChatParticipantNotFoundException
import com.jujodevs.chirp.chat.domain.exception.MessageNotFoundException
import com.jujodevs.chirp.chat.domain.models.Chat
import com.jujodevs.chirp.chat.domain.models.ChatMessage
import com.jujodevs.chirp.chat.infra.database.entities.ChatMessageEntity
import com.jujodevs.chirp.chat.infra.database.mappers.toChatMessage
import com.jujodevs.chirp.chat.infra.database.repositories.ChatMessageRepository
import com.jujodevs.chirp.chat.infra.database.repositories.ChatParticipantRepository
import com.jujodevs.chirp.chat.infra.database.repositories.ChatRepository
import com.jujodevs.chirp.common.domain.events.chat.ChatEvent
import com.jujodevs.chirp.common.domain.exception.ForbiddenException
import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.ChatMessageId
import com.jujodevs.chirp.common.domain.type.UserId
import com.jujodevs.chirp.common.infra.message_queue.EventPublisher
import org.springframework.cache.annotation.CacheEvict
import org.springframework.context.ApplicationEventPublisher
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ChatMessageService(
    private val chatRepository: ChatRepository,
    private val chatMessageRepository: ChatMessageRepository,
    private val chatParticipantRepository: ChatParticipantRepository,
    private val applicationEventPublisher: ApplicationEventPublisher,
    private val eventPublisher: EventPublisher,
) {

    @Transactional
    @CacheEvict(
        value = ["messages"],
        key = "#chatId",
    )
    fun sendMessage(
        chatId: ChatId,
        senderId: UserId,
        content: String,
        messageId: ChatMessageId? = null,
    ): ChatMessage {
        val chat = chatRepository.findChatById(chatId, senderId)
            ?: throw ChatNotFoundException()
        val sender = chatParticipantRepository.findByIdOrNull(senderId)
            ?: throw ChatParticipantNotFoundException(senderId)

        val savedMessage = chatMessageRepository.saveAndFlush(
            ChatMessageEntity(
                id = messageId,
                content = content.trim(),
                chatId = chatId,
                chat = chat,
                sender = sender,
            )
        )

        eventPublisher.publish(
            event = ChatEvent.NewMessage(
                senderId = sender.userId,
                senderUsername = sender.username,
                recipientIds = chat.participants.map { it.userId }.toSet(),
                chatId = chatId,
                message = savedMessage.content
            )
        )

        return savedMessage.toChatMessage()
    }

    @Transactional
    fun deleteMessage(
        messageId: ChatMessageId,
        requestUserId: UserId,
    ) {
        val message = chatMessageRepository.findByIdOrNull(messageId)
            ?: throw MessageNotFoundException(messageId)

        if (message.sender.userId != requestUserId) {
            throw ForbiddenException()
        }

        chatMessageRepository.deleteById(messageId)

        applicationEventPublisher.publishEvent(
            MessageDeleteEvent(
                chatId = message.chatId,
                messageId = messageId,
            )
        )

        evictMessagesCache(message.chatId)
    }

    @CacheEvict(
        value = ["messages"],
        key = "#chatId",
    )
    fun evictMessagesCache(chatId: ChatId) {
        // NO_OP: Let Spring handle the cache evict
    }
}