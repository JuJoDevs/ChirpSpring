package com.jujodevs.chirp.chat.infra.messaging

import com.jujodevs.chirp.chat.domain.models.ChatParticipant
import com.jujodevs.chirp.chat.infra.service.ChatParticipantsService
import com.jujodevs.chirp.common.domain.events.user.UserEvent
import com.jujodevs.chirp.common.infra.message_queue.MessageQueues
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Component
class ChatUserEventListener(
    private val chatParticipantsService: ChatParticipantsService,
) {

    @RabbitListener(queues = [MessageQueues.CHAT_USER_EVENTS])
    @Transactional
    fun handleUserEvent(event: UserEvent) {
        when (event) {
            is UserEvent.Verified -> {
                chatParticipantsService.createChatParticipant(
                    chatParticipant = ChatParticipant(
                        userId = event.userId,
                        username = event.username,
                        email = event.email,
                        profilePictureUrl = null,
                    )
                )
            }
            else -> Unit
        }
    }
}