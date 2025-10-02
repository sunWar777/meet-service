package com.luxury.interfaces.rest.mapper

import com.luxury.domain.model.Address
import com.luxury.domain.model.Event
import com.luxury.domain.model.Language
import com.luxury.domain.model.Visibility
import com.luxury.interfaces.rest.dto.request.EventCreateRequest
import com.luxury.interfaces.rest.dto.request.EventUpdateRequest
import java.time.OffsetDateTime
import java.util.UUID

/* =========================
 * helpers: string → enum
 * ========================= */
private fun String.toVisibilityOrThrow(): Visibility =
    try {
        Visibility.valueOf(this.uppercase())
    } catch (e: IllegalArgumentException) {
        throw IllegalArgumentException("Unsupported visibility: $this (allowed: PUBLIC|PRIVATE)")
    }

/* ============================================
 * PATCH доменной сущности из Update-запроса
 * (копия Event с обновлёнными полями)
 * ============================================ */
fun Event.patch(req: EventUpdateRequest, now: OffsetDateTime): Event {

    val address = Address(
        cityCode = req.cityCode ?: this.address.cityCode,
        countryCode = req.countryCode ?: this.address.countryCode,
        venueName = req.venueName ?: this.address.venueName,
        lat = req.mapLat ?: this.address.lat,
        lng = req.mapLng ?: this.address.lng,
        addressLine = req.addressLine ?: this.address.addressLine
    )

    return this.copy(
        title = req.title ?: this.title,
        languageCode = req.languageCode ?: this.languageCode,
        description = req.description ?: this.description,
        coverUrl = req.coverUrl ?: this.coverUrl,
        dateStart = req.dateStart ?: this.dateStart,
        dateEnd = req.dateEnd ?: this.dateEnd,
        timezone = req.timezone ?: this.timezone,
        address = address,
        dressCode = req.dressCode ?: this.dressCode,
        perkDrinks = req.perkDrinks ?: this.perkDrinks,
        perkShisha = req.perkShisha ?: this.perkShisha,
        perkFreeEntry = req.perkFreeEntry ?: this.perkFreeEntry,
        visibility = req.visibility?.let { it.toVisibilityOrThrow() } ?: this.visibility,
        updatedAt = now
    )
}


/* =================================================================
 * (опционально) Запрос на создание → поля для use-case CreateEvent
 * Здесь мы не создаём сам доменный Event, чтобы не дублировать
 * бизнес-инициализацию — это делает use-case.
 * ================================================================= */
data class CreateEventParams(
    val organizerId: UUID,
    val topicId: UUID,
    val title: String,
    val description: String?,
    val coverUrl: String?,
    val dateStart: OffsetDateTime,
    val dateEnd: OffsetDateTime,
    val timezone: String,
    val cityCode: String?,
    val countryCode: String?,
    val languageCode: String?,
    val venueName: String?,
    val mapLat: Double?,
    val mapLng: Double?,
    val addressLine: String?,
    val dressCode: String?,
    val perkDrinks: Boolean,
    val perkShisha: Boolean,
    val perkFreeEntry: Boolean,
    val visibility: Visibility
)

fun EventCreateRequest.toParams(): CreateEventParams =
    CreateEventParams(
        organizerId = organizerId,
        topicId = topicId,
        title = title,
        description = description,
        coverUrl = coverUrl,
        dateStart = dateStart,
        dateEnd = dateEnd,
        timezone = timezone,
        cityCode = cityCode,
        countryCode = countryCode,
        languageCode = languageCode,
        venueName = venueName,
        mapLat = mapLat,
        mapLng = mapLng,
        addressLine = addressLine,
        dressCode = dressCode,
        perkDrinks = perkDrinks,
        perkShisha = perkShisha,
        perkFreeEntry = perkFreeEntry,
        visibility = visibility.toVisibilityOrThrow()
    )