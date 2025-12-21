package com.jujodevs.chirp.user.domain.exception

private const val EXCEPTION_MESSAGE = "User not found."

class UserNotFoundException: RuntimeException(EXCEPTION_MESSAGE)