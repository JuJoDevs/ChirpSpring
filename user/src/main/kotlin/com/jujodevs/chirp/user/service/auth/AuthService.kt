package com.jujodevs.chirp.user.service.auth

import com.jujodevs.chirp.user.domain.model.AuthenticateUser
import com.jujodevs.chirp.user.domain.model.User

interface AuthService {
    fun register(email: String, username: String, password: String): User
    fun login(email: String, password: String): AuthenticateUser
    fun refresh(refreshToken: String): AuthenticateUser
    fun logout(refreshToken: String)
}