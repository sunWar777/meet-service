package com.luxury.app.query

import com.luxury.domain.port.query.EventQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class GetEventDetails(
    private val repo: EventQueryRepository
) {
    suspend operator fun invoke(id: UUID) = repo.findById(id)
}