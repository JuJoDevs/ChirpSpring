package com.jujodevs.chirp.common.service.jwt

import com.jujodevs.chirp.common.domain.exception.InvalidTokenException
import com.jujodevs.chirp.common.domain.type.UserId
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import java.util.UUID
import kotlin.io.encoding.Base64

private const val BEARER_PREFIX = "Bearer "
private const val TYPE_CLAIM_KEY = "claim"
private const val ACCESS_TYPE_CLAIM = "access"
private const val REFRESH_TYPE_CLAIM = "refresh"
private const val INVALID_TOKEN_MESSAGE = "The attached JWT token is not valid"

@Service
class DefaultJwtService(
    @param:Value($$"${jwt.secret}") private val secretBase64: String,
    @param:Value($$"${jwt.expiration-minutes}") private val expirationMinutes: Int,
): JwtService {
    private val secretKey = Keys.hmacShaKeyFor(
        Base64.decode(secretBase64)
    )
    private val accessTokenValidityMs: Long = expirationMinutes.toLong() * 60L * 1000L
    override val refreshTokenValidityMs: Long = 30L * 24L * 60L * 60L * 1000L

    override fun generateAccessToken(userId: UserId): String {
        return generateToken(
            userId = userId,
            type = ACCESS_TYPE_CLAIM,
            expiry = accessTokenValidityMs
        )
    }

    override fun generateRefreshToken(userId: UserId): String {
        return generateToken(
            userId = userId,
            type = REFRESH_TYPE_CLAIM,
            expiry = refreshTokenValidityMs
        )
    }

    override fun validateAccessToken(token: String): Boolean {
        val claims = parseAllClaims(token) ?: return false
        val tokenType = claims[TYPE_CLAIM_KEY] as? String ?: return false
        return tokenType == ACCESS_TYPE_CLAIM
    }

    override fun validateRefreshToken(token: String): Boolean {
        val claims = parseAllClaims(token) ?: return false
        val tokenType = claims[TYPE_CLAIM_KEY] as? String ?: return false
        return tokenType == REFRESH_TYPE_CLAIM
    }

    override fun getUserIdFromToken(token: String): UserId {
        val claims = parseAllClaims(token) ?: throw InvalidTokenException(
            message = INVALID_TOKEN_MESSAGE,
        )
        return UUID.fromString(claims.subject)
    }

    private fun generateToken(
        userId: UserId,
        type: String,
        expiry: Long,
    ): String {
        val now = Date()
        val expiryDate = Date(now.time + expiry)
        return Jwts.builder()
            .subject(userId.toString())
            .claim(TYPE_CLAIM_KEY, type)
            .issuedAt(now)
            .expiration(expiryDate)
            .signWith(secretKey, Jwts.SIG.HS256)
            .compact()
    }

    private fun parseAllClaims(token: String): Claims? {
        val rawToken = if (token.startsWith(BEARER_PREFIX)) {
            token.removePrefix(BEARER_PREFIX)
        } else token

        return try {
            Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(rawToken)
                .payload
        } catch (_: Exception) {
            null
        }
    }
}