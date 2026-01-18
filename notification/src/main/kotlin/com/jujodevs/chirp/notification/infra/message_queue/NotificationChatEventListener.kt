package com.jujodevs.chirp.notification.infra.message_queue

import com.jujodevs.chirp.common.domain.events.chat.ChatEvent
import com.jujodevs.chirp.common.domain.events.user.UserEvent
import com.jujodevs.chirp.common.infra.message_queue.MessageQueues
import com.jujodevs.chirp.notification.service.EmailService
import com.jujodevs.chirp.notification.service.PushNotificationService
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.time.Duration

@Component
class NotificationChatEventListener(
    private val pushNotificationService: PushNotificationService,
) {

    @RabbitListener(queues = [MessageQueues.NOTIFICATION_CHAT_EVENTS])
    @Transactional
    fun handleUserEvent(event: ChatEvent) {
        when(event) {
            is ChatEvent.NewMessage -> {
                pushNotificationService.sendNewMessageNotifications(
                    recipientUserIds = event.recipientIds.toList(),
                    senderUserId = event.senderId,
                    senderUsername = event.senderUsername,
                    message = event.message,
                    chatId = event.chatId,
                )
            }
        }
    }
}