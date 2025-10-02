package com.luxury.event.application.command

import com.luxury.common.command.Command
import com.luxury.domain.model.Visibility
import java.time.OffsetDateTime
import java.util.UUID

data class CreateEventCommand(
    val organizerId: UUID,
    val topicId: UUID,
    val title: String,
    val slug: String,
    val description: String?,
    val coverUrl: String?,
    val dateStart: OffsetDateTime,
    val dateEnd: OffsetDateTime,
    val timezone: String,
    val cityCode: String,
    val countryCode: String,
    val languageCode: String?,
    val venueName: String?,
    val mapLat: Double?,
    val mapLng: Double?,
    val addressLine: String?,
    val dressCode: String?,
    val perkDrinks: Boolean,
    val perkShisha: Boolean,
    val perkFreeEntry: Boolean,
    val visibility: Visibility,
    val id: UUID? = null
) : Command<UUID>