package com.luxury.interfaces.rest.dto

import java.time.OffsetDateTime
import java.util.UUID


/**
 * DTO для карточки события в списках (лента).
 */
data class EventDto(
    val id: UUID,
    val title: String,
    val coverUrl: String?,
    val dateStart: OffsetDateTime,
    val city: String,
    val area: String
)