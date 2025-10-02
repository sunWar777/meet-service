package com.luxury.infra.persistente.repo.query

import com.luxury.domain.model.Organizer
import com.luxury.domain.port.query.OrganizerQueryRepository
import com.luxury.infra.persistente.entity.OrganizerEntity
import com.luxury.infra.persistente.mapper.OrganizerMapper
import com.luxury.infra.persistente.repo.panace.OrganizerPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
class OrganizerQueryRepositoryImpl @Inject constructor(
    private val panache: OrganizerPanacheRepository
) : OrganizerQueryRepository {

    override suspend fun findById(id: UUID): Organizer? =
        Panache.withSession {
            panache.findById(id)
        }.awaitSuspending<OrganizerEntity>().let(OrganizerMapper::toDomain)
}