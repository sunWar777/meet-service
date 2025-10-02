package com.luxury.interfaces.rest.dto

import java.time.OffsetDateTime
import java.util.UUID

/**
 * DTO для подробной информации о событии.
 */
data class Event(
    val id: UUID,
    val title: String,
    val description: String?,
    val coverUrl: String?,
    val dateStart: OffsetDateTime,
    val dateEnd: OffsetDateTime,
    val city: String,
    val area: String,
    val venueName: String?,
    val media: List<MediaDto> = emptyList()
)