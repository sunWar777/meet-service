package com.luxury.app.command

import com.luxury.domain.model.Address
import com.luxury.domain.model.Event
import com.luxury.domain.model.Status
import com.luxury.domain.model.Visibility
import com.luxury.domain.port.command.EventCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import java.time.OffsetDateTime
import java.util.UUID
import java.time.Clock

@ApplicationScoped
class CreateEvent(
    private val repo: EventCommandRepository,
    private val clock: Clock
) {
    suspend operator fun invoke(p: Params): Event {
        val now = OffsetDateTime.now(clock)
        val address = Address(
            cityCode = p.cityCode,
            countryCode = p.countryCode,
            venueName = p.venueName,
            lat = p.mapLat,
            lng = p.mapLng,
            addressLine = p.addressLine
        )
        val e = Event(
            id = p.id ?: UUID.randomUUID(),
            organizerId = p.organizerId,
            topicId = p.topicId,
            title = p.title,
            description = p.description,
            coverUrl = p.coverUrl,
            dateStart = p.dateStart,
            dateEnd = p.dateEnd,
            timezone = p.timezone,
            address,
            languageCode = p.languageCode,
            dressCode = p.dressCode,
            perkDrinks = p.perkDrinks,
            perkShisha = p.perkShisha,
            perkFreeEntry = p.perkFreeEntry,
            visibility = p.visibility,
            status = Status.DRAFT,
            rejectionReason = null,
            views = 0,
            favorites = 0,
            lastCheckedAt = null,
            createdAt = now,
            updatedAt = now,
            publishedAt = null,
            media = emptyList()
        )
        return repo.save(e)
    }

    data class Params(
        val organizerId: UUID,
        val topicId: UUID,
        val title: String,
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
    )
}