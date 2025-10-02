package com.luxury.event.domain.port

import com.luxury.event.domain.model.Event
import java.util.UUID

interface EventRepository {
    fun findById(id: UUID): Event?
    fun findBySlug(slug: String): Event?
    fun save(event: Event)
    fun deleteById(id: UUID)
}