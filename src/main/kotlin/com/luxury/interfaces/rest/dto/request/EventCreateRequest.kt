package com.luxury.interfaces.rest.dto.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import java.time.OffsetDateTime
import java.util.UUID

/**
 * DTO для создания события (API-запрос).
 */
data class EventCreateRequest(
    @field:NotNull
    val organizerId: UUID,

    @field:NotNull
    val topicId: UUID,

    @field:NotBlank
    @field:Size(max = 120)
    val title: String,

    @field:Size(max = 10_000)
    val description: String? = null,

    val coverUrl: String? = null,

    @field:NotNull
    val dateStart: OffsetDateTime,

    @field:NotNull
    val dateEnd: OffsetDateTime,

    @field:NotBlank
    val timezone: String,

    @field:NotBlank
    val cityCode: String,

    @field:NotBlank
    val countryCode: String,

    @field:NotBlank
    val languageCode: String? = null,

    val venueName: String? = null,
    val mapLat: Double? = null,
    val mapLng: Double? = null,
    val addressLine: String? = null,
    val dressCode: String? = null,

    val perkDrinks: Boolean = false,
    val perkShisha: Boolean = false,
    val perkFreeEntry: Boolean = false,

    @field:Pattern(regexp = "PUBLIC|PRIVATE")
    val visibility: String = "PUBLIC"
)