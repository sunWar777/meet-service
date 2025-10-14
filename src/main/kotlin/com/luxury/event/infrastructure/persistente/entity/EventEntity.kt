package com.luxury.event.infrastructure.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.util.UUID

@Entity
@Table(name = "events")
class EventEntity : PanacheEntityBase() {

    @Id
    var id: UUID? = null // DEFAULT gen_random_uuid() в БД; если хочешь пользоваться дефолтом — не заполняй id в коде.

    @Column(name = "organizer_id", nullable = false)
    var organizerId: UUID? = null

    @Column(name = "topic_id", nullable = false)
    var topicId: UUID? = null

    @Column(name = "title", nullable = false, length = 255)
    var title: String? = null

    @Column(name = "description", columnDefinition = "text")
    var description: String? = null

    @Column(name = "cover_url", columnDefinition = "text")
    var coverUrl: String? = null

    @Column(name = "date_start", nullable = false)
    var dateStart: OffsetDateTime? = null // TIMESTAMPTZ

    @Column(name = "date_end", nullable = false)
    var dateEnd: OffsetDateTime? = null // TIMESTAMPTZ

    @Column(name = "timezone", columnDefinition = "text")
    var timezone: String? = null // TEXT

    // В БД у тебя CHAR(5). Чтобы Hibernate не ругался, явно укажем CHAR:
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "country_code", nullable = false, length = 5, columnDefinition = "char(5)")
    var countryCode: String? = null

    @Column(name = "city_code", nullable = false, length = 32)
    var cityCode: String? = null

    @Column(name = "language_code", nullable = false, length = 5)
    var languageCode: String? = null

    @Column(name = "venue_name", length = 255)
    var venueName: String? = null

    @Column(name = "map_lat")
    var mapLat: Double? = null // DOUBLE PRECISION

    @Column(name = "map_lng")
    var mapLng: Double? = null // DOUBLE PRECISION

    @Column(name = "address_line", length = 255)
    var addressLine: String? = null

    @Column(name = "dress_code", length = 80)
    var dressCode: String? = null

    @Column(name = "perk_drinks", nullable = false)
    var perkDrinks: Boolean = false

    @Column(name = "perk_shisha", nullable = false)
    var perkShisha: Boolean = false

    @Column(name = "perk_free_entry", nullable = false)
    var perkFreeEntry: Boolean = false

    @Column(name = "visibility", length = 32)
    var visibility: String? = null

    @Column(name = "status", length = 32)
    var status: String? = null

    @Column(name = "rejection_reason", columnDefinition = "text")
    var rejectionReason: String? = null

    @Column(name = "views", nullable = false)
    var views: Long = 0 // BIGINT DEFAULT 0

    @Column(name = "favorites", nullable = false)
    var favorites: Long = 0 // BIGINT DEFAULT 0

    @Column(name = "last_checked_at")
    var lastCheckedAt: OffsetDateTime? = null // TIMESTAMPTZ

    // В БД DEFAULT now(); чтобы дефолт отрабатывал со стороны БД, помечаем как insertable=false
    @Column(name = "created_at", insertable = false, updatable = false)
    var createdAt: OffsetDateTime? = null // TIMESTAMPTZ DEFAULT now()

    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null // TIMESTAMPTZ

    @Column(name = "published_at")
    var publishedAt: OffsetDateTime? = null // TIMESTAMPTZ
}