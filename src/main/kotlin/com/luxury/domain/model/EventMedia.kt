package com.luxury.domain.model

import java.util.*

/**
 * Доменная сущность для медиа, привязанного к событию.
 */
data class EventMedia(
    val id: UUID,
    val eventId: UUID,
    val kind: String,           // например: "image", "video"
    val url: String,
    val width: Int?,
    val height: Int?,
    val contentType: String?,
    val sizeBytes: Long?,
    val sortOrder: Int = 0
)