package com.jujodevs.chirp.user.domain.exception

private const val EXCEPTION_MESSAGE = "Email is not verified"

class EmailNotVerifiedException: RuntimeException(EXCEPTION_MESSAGE)