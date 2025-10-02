package com.luxury.infra.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.*

@Entity
@Table(name = "event_media")
class EventMediaEntity : PanacheEntityBase() {

    @Id
    var id: UUID? = null

    @Column(name = "event_id", nullable = false)
    lateinit var eventId: UUID

    lateinit var kind: String

    @Column(name = "url", columnDefinition = "text")
    lateinit var url: String

    var width: Int? = null
    var height: Int? = null

    @Column(name = "content_type")
    var contentType: String? = null

    @Column(name = "size_bytes")
    var sizeBytes: Long? = null

    @Column(name = "sort_order")
    var sortOrder: Int = 0
}