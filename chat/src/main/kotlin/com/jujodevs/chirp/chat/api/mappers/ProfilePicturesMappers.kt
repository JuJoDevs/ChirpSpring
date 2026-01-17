package com.jujodevs.chirp.chat.api.mappers

import com.jujodevs.chirp.chat.api.dto.PictureUploadResponse
import com.jujodevs.chirp.chat.domain.models.ProfilePictureUploadCredentials

fun ProfilePictureUploadCredentials.toResponse(): PictureUploadResponse {
    return PictureUploadResponse(
        uploadUrl = uploadUrl,
        publicUrl = publicUrl,
        headers = headers,
        expiresAt = expiresAt,
    )
}