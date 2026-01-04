package com.jujodevs.chirp.chat.infra.database.repositories

import com.jujodevs.chirp.chat.infra.database.entities.ChatEntity
import com.jujodevs.chirp.common.domain.type.ChatId
import com.jujodevs.chirp.common.domain.type.UserId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ChatRepository: JpaRepository<ChatEntity, ChatId> {
    @EntityGraph(attributePaths = ["participants", "creator"])
    @Query("""
        SELECT c
        FROM ChatEntity c
        JOIN c.participants p
        WHERE c.id = :id
        AND p.userId = :userId
    """)
    fun findChatById(id: ChatId, userId: UserId): ChatEntity?

    @EntityGraph(attributePaths = ["participants", "creator"])
    @Query("""
        SELECT DISTINCT c
        FROM ChatEntity c
        JOIN c.participants p
        WHERE p.userId = :userId
    """)
    fun findAllByUserId(userId: String): List<ChatEntity>
}