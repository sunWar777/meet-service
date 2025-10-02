package com.luxury.infra.persistente.repo.command

import com.luxury.domain.model.Organizer
import com.luxury.domain.port.command.OrganizerCommandRepository
import com.luxury.infra.persistente.mapper.OrganizerMapper
import com.luxury.infra.persistente.entity.OrganizerEntity
import com.luxury.infra.persistente.repo.panace.OrganizerPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
class OrganizerCommandRepositoryImpl @Inject constructor(
    private val panache: OrganizerPanacheRepository
) : OrganizerCommandRepository {

    override suspend fun save(o: Organizer): Organizer =
        Panache.withTransaction {
            val e = OrganizerMapper.toEntity(o)
            panache.persist(e).replaceWith(e)
        }.awaitSuspending<OrganizerEntity>().let(OrganizerMapper::toDomain)

    override suspend fun exists(id: UUID): Boolean =
        Panache.withSession {
            panache.findById(id)
        }.awaitSuspending() != null
}