package com.luxury.interfaces.rest.dto.request

import jakarta.validation.constraints.Size
import java.time.OffsetDateTime

/**
 * DTO для обновления события (API-запрос).
 */
data class EventUpdateRequest(
    @field:Size(max = 120)
    val title: String? = null,

    @field:Size(max = 10_000)
    val description: String? = null,

    val coverUrl: String? = null,
    val dateStart: OffsetDateTime? = null,
    val dateEnd: OffsetDateTime? = null,
    val timezone: String? = null,
    val cityCode: String? = null,
    val countryCode: String? = null,
    val languageCode: String? = null,
    val venueName: String? = null,
    val mapLat: Double? = null,
    val mapLng: Double? = null,
    val addressLine: String? = null,
    val dressCode: String? = null,
    val perkDrinks: Boolean? = null,
    val perkShisha: Boolean? = null,
    val perkFreeEntry: Boolean? = null,
    val visibility: String? = null
)