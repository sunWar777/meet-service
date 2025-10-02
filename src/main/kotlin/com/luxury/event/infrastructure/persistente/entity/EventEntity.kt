package com.luxury.event.infrastructure.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "events")
class EventEntity : PanacheEntityBase() {

    @Id
    var id: UUID? = null

    @Column(name = "organizer_id", nullable = false)
    var organizerId: UUID? = null

    @Column(name = "topic_id", nullable = false)
    var topicId: UUID? = null

    @Column(nullable = false)
    var title: String? = null

    @Column(columnDefinition = "text")
    var description: String? = null

    @Column(name = "cover_url", columnDefinition = "text")
    var coverUrl: String? = null

    @Column(name = "date_start", nullable = false)
    var dateStart: OffsetDateTime? = null

    @Column(name = "date_end", nullable = false)
    var dateEnd: OffsetDateTime? = null

    @Column(columnDefinition = "text")
    var timezone: String? = null

    @Column(name = "country_code", nullable = false)
    var countryCode: String? = null

    @Column(name = "city_code", nullable = false)
    var cityCode: String? = null

    @Column(name = "language_code", nullable = false)
    var languageCode: String? = null

    @Column(name = "venue_name")
    var venueName: String? = null

    @Column(name = "map_lat")
    var mapLat: Double? = null

    @Column(name = "map_lng")
    var mapLng: Double? = null

    @Column(name = "address_line")
    var addressLine: String? = null

    @Column(name = "dress_code")
    var dressCode: String? = null

    @Column(name = "perk_drinks")
    var perkDrinks: Boolean = false

    @Column(name = "perk_shisha")
    var perkShisha: Boolean = false

    @Column(name = "perk_free_entry")
    var perkFreeEntry: Boolean = false

    @Column(name = "visibility")
    var visibility: String? = null

    @Column(name = "status")
    var status: String? = null

    @Column(name = "rejection_reason")
    var rejectionReason: String? = null

    @Column(name = "views")
    var views: Long = 0

    @Column(name = "favorites")
    var favorites: Long = 0

    @Column(name = "last_checked_at")
    var lastCheckedAt: OffsetDateTime? = null

    @Column(name = "created_at")
    var createdAt: OffsetDateTime? = null

    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null

    @Column(name = "published_at")
    var publishedAt: OffsetDateTime? = null
}