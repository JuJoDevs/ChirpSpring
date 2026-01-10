package com.jujodevs.chirp.chat.infra.service

import com.jujodevs.chirp.chat.domain.exception.ChatParticipantNotFoundException
import com.jujodevs.chirp.chat.domain.exception.InvalidChatSizeException
import com.jujodevs.chirp.chat.domain.models.Chat
import com.jujodevs.chirp.chat.infra.database.entities.ChatEntity
import com.jujodevs.chirp.chat.infra.database.mappers.toChat
import com.jujodevs.chirp.chat.infra.database.repositories.ChatParticipantRepository
import com.jujodevs.chirp.chat.infra.database.repositories.ChatRepository
import com.jujodevs.chirp.common.domain.type.UserId
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ChatService(
    private val chatRepository: ChatRepository,
    private val chatParticipantRepository: ChatParticipantRepository,
) {

    @Transactional
    fun createChat(
        creatorId: UserId,
        otherUserIds: Set<UserId>
    ): Chat {
        val otherParticipants = chatParticipantRepository.findByUserIdIn(
            userIds = otherUserIds
        )

        val allParticipants = (otherParticipants + creatorId)
        if (allParticipants.size < 2) throw InvalidChatSizeException()

        val creator = chatParticipantRepository.findByIdOrNull(creatorId)
            ?: throw ChatParticipantNotFoundException(creatorId)

        return chatRepository.save(
            ChatEntity(
                creator = creator,
                participants = setOf(creator) + otherParticipants
            )
        ).toChat(lastMessage = null)
    }
}