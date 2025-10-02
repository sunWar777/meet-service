package com.luxury.app.query

import com.luxury.domain.port.query.OrganizerQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class GetOrganizer(
    private val repo: OrganizerQueryRepository
) {
    suspend operator fun invoke(id: UUID) = repo.findById(id)
}