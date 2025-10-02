package com.luxury.app.query

import com.luxury.domain.model.Status
import com.luxury.domain.port.query.EventQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import java.time.OffsetDateTime


@ApplicationScoped
class GetPublicEvents(
    private val repo: EventQueryRepository
) {
    suspend operator fun invoke(from: OffsetDateTime, status: Status, limit: Int, offset: Int) =
        repo.list(from, status, limit, offset)
}