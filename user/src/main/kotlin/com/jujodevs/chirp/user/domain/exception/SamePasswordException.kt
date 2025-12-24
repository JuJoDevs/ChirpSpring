package com.jujodevs.chirp.user.domain.exception

private const val EXCEPTION_MESSAGE = "The new password cannot be equal"

class SamePasswordException: RuntimeException(EXCEPTION_MESSAGE)