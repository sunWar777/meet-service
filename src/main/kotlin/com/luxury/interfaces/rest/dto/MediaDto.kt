package com.luxury.interfaces.rest.dto

import java.util.UUID

data class MediaDto(
    val id: UUID,
    val kind: String,        // "image", "video" и т.д.
    val url: String,
    val sortOrder: Int = 0
)