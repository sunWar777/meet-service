package com.luxury.domain.port.query

import com.luxury.domain.model.Organizer
import java.util.UUID

interface OrganizerQueryRepository {
    suspend fun findById(id: UUID): Organizer?
}