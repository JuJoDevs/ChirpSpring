package com.jujodevs.chirp.chat.api.websocket

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "chirp.web-socket")
data class WebSocketProperties(
    val allowedOrigins: List<String>
)