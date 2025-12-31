package com.jujodevs.chirp.user.service.emailverification

import com.jujodevs.chirp.user.domain.model.EmailVerificationToken
import com.jujodevs.chirp.user.domain.model.User

interface EmailVerificationService {
    fun resendVerificationEmail(email: String)
    fun createVerificationToken(email: String): EmailVerificationToken
    fun verifyEmail(token: String): User
    fun cleanupExpiredTokens()
}