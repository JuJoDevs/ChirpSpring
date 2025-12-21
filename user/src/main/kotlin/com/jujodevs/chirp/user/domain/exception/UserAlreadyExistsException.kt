package com.jujodevs.chirp.user.domain.exception

private const val EXCEPTION_MESSAGE = "A user with this username or email already exists."

class UserAlreadyExistsException: RuntimeException(EXCEPTION_MESSAGE)