package com.luxury.infra.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "topics")
class TopicEntity : PanacheEntityBase() {
    @Id
    var id: UUID? = null

    @Column(nullable = false, unique = true, length = 80)
    lateinit var slug: String

    @Column(nullable = false, length = 160)
    lateinit var title: String

    @Column(columnDefinition = "text")
    var description: String? = null

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    var createdAt: OffsetDateTime? = null

    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null
}