package com.luxury.event.domain.model

import com.luxury.domain.model.Address
import com.luxury.domain.model.Status
import com.luxury.domain.model.Visibility
import java.time.OffsetDateTime
import java.util.UUID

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
    var publishedAt: OffsetDateTime?
)