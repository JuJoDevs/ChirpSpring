package com.jujodevs.chirp.chat.infra.service

import com.jujodevs.chirp.chat.domain.models.ChatParticipant
import com.jujodevs.chirp.chat.infra.database.mappers.toChatParticipant
import com.jujodevs.chirp.chat.infra.database.mappers.toChatParticipantEntity
import com.jujodevs.chirp.chat.infra.database.repositories.ChatParticipantRepository
import com.jujodevs.chirp.common.domain.type.UserId
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class ChatParticipantsService(
    private val chatParticipantRepository: ChatParticipantRepository
) {
    fun createChatParticipant(
        chatParticipant: ChatParticipant,
    ) {
        chatParticipantRepository.save(
            chatParticipant.toChatParticipantEntity()
        )
    }

    fun findChatParticipantById(userId: UserId): ChatParticipant? {
        return chatParticipantRepository.findByIdOrNull(userId)?.toChatParticipant()
    }

    fun findChatParticipantByEmailOrUsername(
        query: String
    ): ChatParticipant? {
        val normalizedQuery = query.lowercase().trim()
        return chatParticipantRepository.findByEmailOrUsername(
            query = normalizedQuery
        )?.toChatParticipant()
    }
}