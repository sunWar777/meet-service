package com.luxury.app.command

import com.luxury.domain.model.Address
import com.luxury.domain.model.Event
import com.luxury.domain.model.Visibility
import com.luxury.domain.port.command.EventCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import java.time.OffsetDateTime
import java.util.UUID
import java.time.Clock

@ApplicationScoped
class UpdateEvent(
    private val repo: EventCommandRepository,
    private val clock: Clock
) {
    suspend operator fun invoke(id: UUID, p: Patch): Event {
        val e = repo.findByIdForUpdate(id) ?: error("Event $id not found")
        val now = OffsetDateTime.now(clock)

        val address = Address(
            cityCode = p.cityCode ?: e.address.cityCode,
            countryCode = p.countryCode ?: e.address.countryCode,
            venueName = p.venueName ?: e.address.venueName,
            lat = p.mapLat ?: e.address.lat,
            lng = p.mapLng ?: e.address.lng,
            addressLine = p.addressLine ?: e.address.addressLine
        )

        val updated = e.copy(
            title = p.title ?: e.title,
            description = p.description ?: e.description,
            coverUrl = p.coverUrl ?: e.coverUrl,
            dateStart = p.dateStart ?: e.dateStart,
            dateEnd = p.dateEnd ?: e.dateEnd,
            timezone = p.timezone ?: e.timezone,
            address = address,
            dressCode = p.dressCode ?: e.dressCode,
            perkDrinks = p.perkDrinks ?: e.perkDrinks,
            perkShisha = p.perkShisha ?: e.perkShisha,
            perkFreeEntry = p.perkFreeEntry ?: e.perkFreeEntry,
            visibility = p.visibility ?: e.visibility,
            updatedAt = now
        )
        return repo.save(updated)
    }

    data class Patch(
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
    )
}