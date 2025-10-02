package com.luxury.infra.persistente.repo.command

import com.luxury.domain.model.Event
import com.luxury.domain.port.command.EventCommandRepository
import com.luxury.infra.persistente.entity.EventEntity
import com.luxury.infra.persistente.mapper.EventMapper
import com.luxury.infra.persistente.repo.panace.EventPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import jakarta.persistence.LockModeType
import java.util.UUID

@ApplicationScoped
class EventCommandRepositoryImpl @Inject constructor(
    private val panache: EventPanacheRepository
) : EventCommandRepository {


    override suspend fun findByIdForUpdate(id: UUID): Event? =
        Panache.withTransaction {
            panache.find("id = ?1", id)
                .withLock<EventEntity>(LockModeType.PESSIMISTIC_WRITE)
                .firstResult<EventEntity>()
        }.awaitSuspending<EventEntity>()
            .let(EventMapper::toDomainFromEntity)

    override suspend fun save(event: Event): Event =
        Panache.withTransaction {
            val entity = EventMapper.toEntity(event)
            panache.persist(entity)
                .replaceWith(entity)
        }.awaitSuspending<EventEntity>()
            .let(EventMapper::toDomainFromEntity)
}