package com.jujodevs.chirp.user.api.util

import com.jujodevs.chirp.user.domain.exception.UnauthorizedException
import com.jujodevs.chirp.common.domain.type.UserId
import org.springframework.security.core.context.SecurityContextHolder

val requestUserId: UserId
    get() = SecurityContextHolder.getContext().authentication?.principal as? UserId
        ?: throw UnauthorizedException()
