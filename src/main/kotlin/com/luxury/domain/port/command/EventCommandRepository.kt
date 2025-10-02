package com.luxury.domain.port.command

import com.luxury.domain.model.Event
import java.util.*

interface EventCommandRepository {
    suspend fun findByIdForUpdate(id: UUID): Event?
    suspend fun save(event: Event): Event
}