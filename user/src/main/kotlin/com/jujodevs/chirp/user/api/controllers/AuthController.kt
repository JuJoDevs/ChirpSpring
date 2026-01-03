package com.jujodevs.chirp.user.api.controllers

import com.jujodevs.chirp.user.api.config.IpRateLimit
import com.jujodevs.chirp.user.api.dto.AuthenticateUserDto
import com.jujodevs.chirp.user.api.dto.ChangePasswordRequest
import com.jujodevs.chirp.user.api.dto.EmailRequest
import com.jujodevs.chirp.user.api.dto.LoginRequest
import com.jujodevs.chirp.user.api.dto.RefreshRequest
import com.jujodevs.chirp.user.api.dto.RegisterRequest
import com.jujodevs.chirp.user.api.dto.ResetPasswordRequest
import com.jujodevs.chirp.user.api.dto.UserDto
import com.jujodevs.chirp.user.api.mappers.toAuthenticateUserDto
import com.jujodevs.chirp.user.api.mappers.toUserDto
import com.jujodevs.chirp.user.api.util.requestUserId
import com.jujodevs.chirp.user.domain.model.AuthenticateUser
import com.jujodevs.chirp.common.domain.type.UserId
import com.jujodevs.chirp.user.infra.ratelimiting.EmailRateLimiter
import com.jujodevs.chirp.user.service.auth.AuthService
import com.jujodevs.chirp.user.service.emailverification.EmailVerificationService
import com.jujodevs.chirp.user.service.passwordreset.PasswordResetService
import jakarta.validation.Valid
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.TimeUnit

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService,
    private val emailVerificationService: EmailVerificationService,
    private val passwordResetService: PasswordResetService,
    private val emailRateLimiter: EmailRateLimiter,
) {
    @PostMapping("/register")
    @IpRateLimit(
        request = 10,
        duration = 1L,
        unit = TimeUnit.HOURS,
    )
    fun register(
        @Valid @RequestBody body: RegisterRequest
    ): UserDto {
        return authService.register(
            email = body.email,
            username = body.username,
            password = body.password,
        ).toUserDto()
    }

    @PostMapping("/login")
    @IpRateLimit(
        request = 10,
        duration = 1L,
        unit = TimeUnit.HOURS,
    )
    fun login(
        @RequestBody body: LoginRequest
    ): AuthenticateUserDto {
        return authService.login(
            email = body.email,
            password = body.password
        ).toAuthenticateUserDto()
    }

    @PostMapping("/refresh")
    @IpRateLimit(
        request = 10,
        duration = 1L,
        unit = TimeUnit.HOURS,
    )
    fun refresh(
        @RequestBody body: RefreshRequest
    ): AuthenticateUserDto {
        return authService
            .refresh(body.refreshToken)
            .toAuthenticateUserDto()
    }

    @PostMapping("/logout")
    fun logout(
        @RequestBody body: RefreshRequest
    ) {
        authService.logout(body.refreshToken)
    }

    @PostMapping("/resend-verification")
    @IpRateLimit(
        request = 10,
        duration = 1L,
        unit = TimeUnit.HOURS,
    )
    fun resendVerification(
        @Valid @RequestBody body: EmailRequest
    ) {
        emailRateLimiter.withRateLimit(
            email = body.email
        ) {
            emailVerificationService.resendVerificationEmail(body.email)
        }
    }

    @GetMapping("/verify")
    fun verifyEmail(
        @RequestParam token: String
    ) {
        emailVerificationService.verifyEmail(token)
    }

    @PostMapping("/forgot-password")
    @IpRateLimit(
        request = 10,
        duration = 1L,
        unit = TimeUnit.HOURS,
    )
    fun forgotPassword(
        @Valid @RequestBody body: EmailRequest
    ) {
        passwordResetService.requestPasswordReset(email = body.email)
    }

    @PostMapping("/reset-password")
    fun resetPassword(
        @Valid @RequestBody body: ResetPasswordRequest
    ) {
        passwordResetService.resetPasswordToken(
            token = body.token,
            newPassword = body.newPassword
        )
    }

    @PostMapping("/change-password")
    fun resetPassword(
        @Valid @RequestBody body: ChangePasswordRequest
    ) {
        passwordResetService.changePassword(
            userId = requestUserId,
            oldPassword = body.oldPassword,
            newPassword = body.newPassword,
        )
    }
}