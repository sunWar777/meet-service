package com.luxury.infra.persistente.mapper

import com.luxury.domain.model.Address
import com.luxury.domain.model.Event
import com.luxury.domain.model.Status
import com.luxury.domain.model.Visibility
import com.luxury.infra.persistente.entity.EventEntity
import io.vertx.mutiny.sqlclient.Row

object EventMapper {

    fun toDomainFromEntity(e: EventEntity): Event {

        val address = Address(
            cityCode = requireNotNull(e.cityCode),
            countryCode = requireNotNull(e.countryCode),
            venueName = e.venueName,
            lat = e.mapLat,
            lng = e.mapLng,
            addressLine = e.addressLine
        )

        return Event(
            id = requireNotNull(e.id),
            topicId = requireNotNull(e.topicId),
            organizerId = requireNotNull(e.organizerId),
            title = requireNotNull(e.title),
            description = e.description,
            coverUrl = e.coverUrl,
            dateStart = requireNotNull(e.dateStart),
            dateEnd = requireNotNull(e.dateEnd),
            timezone = requireNotNull(e.timezone),
            languageCode = requireNotNull(e.languageCode),
            address = address,
            dressCode = e.dressCode,
            perkDrinks = e.perkDrinks,
            perkShisha = e.perkShisha,
            perkFreeEntry = e.perkFreeEntry,
            visibility = Visibility.valueOf(requireNotNull(e.visibility)),
            status = Status.valueOf(requireNotNull(e.status)),
            rejectionReason = e.rejectionReason,
            views = e.views,
            favorites = e.favorites,
            lastCheckedAt = e.lastCheckedAt,
            createdAt = requireNotNull(e.createdAt),
            updatedAt = e.updatedAt,
            publishedAt = e.publishedAt,
            media = emptyList() // медиа подгружаем отдельно на чтении при необходимости
        )
    }

    fun toDomainFromRow(r: Row): Event {

        val address = Address(
            cityCode = r.getString("city_code"),
            countryCode = r.getString("country_code"),
            venueName = r.getString("venue_name"),
            lat = r.getDouble("map_lat"),
            lng = r.getDouble("map_lng"),
            addressLine = r.getString("address_line")
        )


        return Event(
            id = r.getUUID("id"),
            organizerId = r.getUUID("organizer_id"),
            topicId = r.getUUID("topic_id"),
            title = r.getString("title"),
            description = r.getString("description"),
            coverUrl = r.getString("cover_url"),
            dateStart = r.getOffsetDateTime("date_start"),
            dateEnd = r.getOffsetDateTime("date_end"),
            address = address,
            timezone = r.getString("timezone"),
            languageCode = r.getString("language_code"),
            status = Status.valueOf(r.getString("status")),
            createdAt = r.getOffsetDateTime("created_at"),
            updatedAt = r.getOffsetDateTime("updated_at"),
            dressCode = r.getString("dress_code"),
            perkDrinks = r.getBoolean("perk_drinks"),
            perkShisha = r.getBoolean("perk_shisha"),
            perkFreeEntry = r.getBoolean("perk_free_entry"),
            visibility = Visibility.valueOf(r.getString("visibility")),
            rejectionReason = r.getString("rejection_reason"),
            views = r.getLong("views"),
            favorites = r.getLong("favorites"),
            lastCheckedAt = r.getOffsetDateTime("last_checked_at"),
            publishedAt = r.getOffsetDateTime("published_at")
        )
    }

    fun toEntity(d: Event): EventEntity = EventEntity().apply {
        id = d.id
        topicId = d.topicId
        organizerId = d.organizerId
        title = d.title
        description = d.description
        coverUrl = d.coverUrl
        dateStart = d.dateStart
        dateEnd = d.dateEnd
        timezone = d.timezone
        cityCode = d.address.cityCode
        countryCode = d.address.countryCode
        venueName = d.address.venueName
        mapLat = d.address.lat
        mapLng = d.address.lng
        addressLine = d.address.addressLine
        dressCode = d.dressCode
        perkDrinks = d.perkDrinks
        perkShisha = d.perkShisha
        perkFreeEntry = d.perkFreeEntry
        visibility = d.visibility.name
        status = d.status.name
        rejectionReason = d.rejectionReason
        views = d.views
        favorites = d.favorites
        lastCheckedAt = d.lastCheckedAt
        createdAt = d.createdAt
        updatedAt = d.updatedAt
        publishedAt = d.publishedAt
    }
}