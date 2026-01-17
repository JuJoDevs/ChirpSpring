package com.jujodevs.chirp.chat.api.websocket

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Configuration
import org.springframework.web.socket.config.annotation.EnableWebSocket
import org.springframework.web.socket.config.annotation.WebSocketConfigurer
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry

@Configuration
@EnableConfigurationProperties(WebSocketProperties::class)
@EnableWebSocket
class WebSocketConfig(
    private val handler: ChatWebSocketHandler,
    private val webSocketProperties: WebSocketProperties
): WebSocketConfigurer {
    override fun registerWebSocketHandlers(registry: WebSocketHandlerRegistry) {
        registry
            .addHandler(handler, "/ws/chat")
            .setAllowedOrigins(
                *webSocketProperties.allowedOrigins.toTypedArray()
            )
    }
}