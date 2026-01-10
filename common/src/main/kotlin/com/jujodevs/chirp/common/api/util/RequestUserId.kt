package com.jujodevs.chirp.common.api.util

import com.jujodevs.chirp.common.domain.exception.UnauthorizedException
import com.jujodevs.chirp.common.domain.type.UserId
import org.springframework.security.core.context.SecurityContextHolder

val requestUserId: UserId
    get() = SecurityContextHolder.getContext().authentication?.principal as? UserId
        ?: throw UnauthorizedException()
