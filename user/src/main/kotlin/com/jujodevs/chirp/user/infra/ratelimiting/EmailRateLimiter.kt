package com.jujodevs.chirp.user.infra.ratelimiting

import com.jujodevs.chirp.user.domain.exception.RateLimitException
import org.springframework.beans.factory.annotation.Value
import org.springframework.core.io.Resource
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.data.redis.core.script.DefaultRedisScript
import org.springframework.stereotype.Component

@Component
class EmailRateLimiter(
    private val redisTemplate: StringRedisTemplate,
    @param:Value($$"${chirp.rate-limit.email.apply-limit}")
    private val applyLimit: Boolean,
) {
    companion object {
        private const val EMAIL_RATE_LIMIT_PREFIX = "email_rate:email"
        private const val EMAIL_ATTEMPT_LIMIT_PREFIX = "email_attempt_count"
    }

    @Value("classpath:email_rate_limit.lua")
    lateinit var rateLimitResource: Resource

    private val rateLimitScript by lazy {
        val script = rateLimitResource.inputStream.use {
            it.readBytes().decodeToString()
        }
        @Suppress("UNCHECKED_CAST")
        DefaultRedisScript(script, List::class.java as Class<List<Long>>)
    }

    fun withRateLimit(
        email: String,
        action: () -> Unit,
    ) {
        if (applyLimit) {
            val normalizedEmail = email.lowercase().trim()

            val rateLimitKey = "$EMAIL_RATE_LIMIT_PREFIX:$normalizedEmail"
            val attemptCountKey = "$EMAIL_ATTEMPT_LIMIT_PREFIX:$normalizedEmail"

            val result = redisTemplate.execute(
                rateLimitScript,
                listOf(rateLimitKey, attemptCountKey)
            )

            val attemptCount = result[0]
            val ttl = result[1]

            if (attemptCount == -1L) {
                throw RateLimitException(resetsInSeconds = ttl)
            }
        }

        action()
    }
}