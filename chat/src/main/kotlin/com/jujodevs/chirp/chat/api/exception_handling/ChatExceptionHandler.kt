package com.jujodevs.chirp.chat.api.exception_handling

import com.jujodevs.chirp.chat.domain.exception.ChatNotFoundException
import com.jujodevs.chirp.chat.domain.exception.ChatParticipantNotFoundException
import com.jujodevs.chirp.chat.domain.exception.InvalidChatSizeException
import com.jujodevs.chirp.chat.domain.exception.InvalidProfilePictureException
import com.jujodevs.chirp.chat.domain.exception.MessageNotFoundException
import com.jujodevs.chirp.chat.domain.exception.StorageException
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ChatExceptionHandler {

    @ExceptionHandler(
        ChatNotFoundException::class,
        MessageNotFoundException::class,
        ChatParticipantNotFoundException::class,
    )
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun onChatNotFound(e: Exception) = mapOf(
        "code" to "NOT_FOUND",
        "message" to e.message,
    )

    @ExceptionHandler(InvalidChatSizeException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun onInvalidChatSize(e: InvalidChatSizeException) = mapOf(
        "code" to "INVALID_CHAT_SIZE",
        "message" to e.message,
    )

    @ExceptionHandler(InvalidProfilePictureException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun onInvalidProfilePictureException(e: InvalidProfilePictureException) = mapOf(
        "code" to "INVALID_PROFILE_PICTURE",
        "message" to e.message,
    )

    @ExceptionHandler(StorageException::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun onStorageException(e: StorageException) = mapOf(
        "code" to "STORAGE_ERROR",
        "message" to e.message,
    )
}