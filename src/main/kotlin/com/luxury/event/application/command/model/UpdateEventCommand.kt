package com.luxury.event.application.command.model

import com.luxury.common.command.Command
import com.luxury.domain.model.Visibility
import java.time.OffsetDateTime
import java.util.UUID

class UpdateEventCommand(
    val title: String? = null,
    val description: String? = null,
    val coverUrl: String? = null,
    val dateStart: OffsetDateTime? = null,
    val dateEnd: OffsetDateTime? = null,
    val timezone: String? = null,
    val countryCode: String? = null,
    val cityCode: String? = null,
    val languageCode: String? = null,
    val venueName: String? = null,
    val mapLat: Double? = null,
    val mapLng: Double? = null,
    val addressLine: String? = null,
    val dressCode: String? = null,
    val perkDrinks: Boolean? = null,
    val perkShisha: Boolean? = null,
    val perkFreeEntry: Boolean? = null,
    val visibility: Visibility? = null
): Command<UUID>