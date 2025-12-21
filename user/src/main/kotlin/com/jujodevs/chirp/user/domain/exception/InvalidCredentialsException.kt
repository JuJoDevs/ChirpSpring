package com.jujodevs.chirp.user.domain.exception

private const val EXCEPTION_MESSAGE = "The entered credentials are invalid."

class InvalidCredentialsException: RuntimeException(EXCEPTION_MESSAGE)