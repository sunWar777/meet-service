package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.UUID

/**
 * Доменная сущность Event (мероприятие).
 * Это чистый Kotlin-класс без аннотаций фреймворков.
 */
data class Event(
    val id: UUID,
    val organizerId: UUID,
    val topicId: UUID,
    val title: String,
    val description: String?,
    val coverUrl: String?,
    val dateStart: OffsetDateTime,
    val dateEnd: OffsetDateTime,
    val timezone: String,
    val address: Address,
    val languageCode: String?,
    val dressCode: String?,
    val perkDrinks: Boolean,
    val perkShisha: Boolean,
    val perkFreeEntry: Boolean,
    val visibility: Visibility,
    var status: Status,
    val rejectionReason: String?,
    val views: Long,
    val favorites: Long,
    val lastCheckedAt: OffsetDateTime?,
    val createdAt: OffsetDateTime,
    var updatedAt: OffsetDateTime?,
    var publishedAt: OffsetDateTime?,
    val media: List<EventMedia> = emptyList()
)