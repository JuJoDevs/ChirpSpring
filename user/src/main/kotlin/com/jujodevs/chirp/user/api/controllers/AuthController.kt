package com.jujodevs.chirp.user.api.controllers

import com.jujodevs.chirp.user.api.dto.AuthenticateUserDto
import com.jujodevs.chirp.user.api.dto.LoginRequest
import com.jujodevs.chirp.user.api.dto.RefreshRequest
import com.jujodevs.chirp.user.api.dto.RegisterRequest
import com.jujodevs.chirp.user.api.dto.UserDto
import com.jujodevs.chirp.user.api.mappers.toAuthenticateUserDto
import com.jujodevs.chirp.user.api.mappers.toUserDto
import com.jujodevs.chirp.user.domain.model.AuthenticateUser
import com.jujodevs.chirp.user.service.auth.AuthService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService
) {
    @PostMapping("/register")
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
    fun login(
        @RequestBody body: LoginRequest
    ): AuthenticateUserDto {
        return authService.login(
            email = body.email,
            password = body.password
        ).toAuthenticateUserDto()
    }

    @PostMapping("/refresh")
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
}