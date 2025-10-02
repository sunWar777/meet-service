package com.luxury.domain.port.command

import com.luxury.domain.model.Organizer
import java.util.UUID

interface OrganizerCommandRepository {
    suspend fun save(o: Organizer): Organizer
    suspend fun exists(id: UUID): Boolean
}