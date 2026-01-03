package com.jujodevs.chirp.user.service.passwordreset

import com.jujodevs.chirp.common.domain.type.UserId

interface PasswordResetService {
    fun requestPasswordReset(email: String)
    fun resetPasswordToken(token: String, newPassword: String)
    fun changePassword(userId: UserId, oldPassword: String, newPassword: String)
    fun cleanupExpiredTokens()
}