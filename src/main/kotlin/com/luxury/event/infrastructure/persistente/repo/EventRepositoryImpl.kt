package com.luxury.event.infrastructure.persistente.repo

import com.luxury.event.domain.model.Event
import com.luxury.event.domain.port.EventRepository
import com.luxury.event.infrastructure.persistente.mapper.EventMapper
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class EventRepositoryImpl(
    private val repository: EventRepositoryPanache,
    private val mapper: EventMapper
) : EventRepository {

    override fun findById(id: UUID): Event {
        TODO("Not yet implemented")
    }

    override fun findBySlug(slug: String): Event {
        TODO("Not yet implemented")
    }

    override fun save(event: Event) {
        TODO("Not yet implemented")
    }

    override fun deleteById(id: UUID) {
        TODO("Not yet implemented")
    }
}