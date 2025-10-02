package com.luxury.domain.port.query

import com.luxury.domain.model.Event
import com.luxury.domain.model.Status
import java.time.OffsetDateTime
import java.util.UUID

interface EventQueryRepository {
    suspend fun list(from: OffsetDateTime, status: Status, limit: Int, offset: Int): List<Event>
    suspend fun count(from: OffsetDateTime,status: Status): Long
    suspend fun findById(id: UUID): Event?
}