package com.jujodevs.chirp.user.domain.exception

private const val PREFIX_EXCEPTION_MESSAGE = "Rate limit exceeded. Please try again in"
private const val SUFFIX_EXCEPTION_MESSAGE = "seconds"

class RateLimitException(
    val resetsInSeconds: Long
): RuntimeException("$PREFIX_EXCEPTION_MESSAGE $resetsInSeconds $SUFFIX_EXCEPTION_MESSAGE")