package com.jujodevs.chirp.chat.api.controllers

import com.jujodevs.chirp.chat.api.dto.ChatParticipantDto
import com.jujodevs.chirp.chat.api.dto.ConfirmProfilePictureRequest
import com.jujodevs.chirp.chat.api.dto.PictureUploadResponse
import com.jujodevs.chirp.chat.api.mappers.toChatParticipantDto
import com.jujodevs.chirp.chat.api.mappers.toResponse
import com.jujodevs.chirp.chat.infra.service.ChatParticipantsService
import com.jujodevs.chirp.chat.infra.service.ProfilePictureService
import com.jujodevs.chirp.common.api.util.requestUserId
import jakarta.persistence.Query
import org.springframework.http.HttpStatus
import org.springframework.util.MimeType
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/participants")
class ChatParticipantController(
    private val chatParticipantsService: ChatParticipantsService,
    private val profilePictureService: ProfilePictureService,
) {

    @GetMapping
    fun getChatParticipantByUserNameOrEmail(
        @RequestParam(required = false) query: String?,
    ): ChatParticipantDto {
        val participant = if (query == null) {
            chatParticipantsService.findChatParticipantById(requestUserId)
        } else {
            chatParticipantsService.findChatParticipantByEmailOrUsername(query)
        }

        return participant?.toChatParticipantDto()
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    }

    @PostMapping("/profile-picture-upload")
    fun getProfilePictureUploadUrl(
        @RequestParam mimeType: String,
    ): PictureUploadResponse {
        return profilePictureService.generateUploadCredentials(
            userId = requestUserId,
            mimeType = mimeType
        ).toResponse()
    }

    @PostMapping("/confirm-profile-picture")
    fun confirmProfilePictureUpload(
        @RequestBody request: ConfirmProfilePictureRequest,
    ) {
        profilePictureService.confirmProfilePictureUpload(
            userId = requestUserId,
            publicUrl = request.publicUrl,
        )
    }

    @DeleteMapping("profile-picture")
    fun deleteProfilePicture() {
        profilePictureService.deleteProfilePicture(requestUserId)
    }
}