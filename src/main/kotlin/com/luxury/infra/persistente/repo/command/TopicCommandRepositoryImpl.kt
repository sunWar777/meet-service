package com.luxury.infra.persistente.repo.command

import com.luxury.domain.model.Topic
import com.luxury.domain.port.command.TopicCommandRepository
import com.luxury.infra.persistente.entity.TopicEntity
import com.luxury.infra.persistente.mapper.EventMapper
import com.luxury.infra.persistente.mapper.TopicMapper
import com.luxury.infra.persistente.repo.panace.TopicPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class TopicCommandRepositoryImpl @Inject constructor(
    private val panache: TopicPanacheRepository
) : TopicCommandRepository {

    override suspend fun save(topic: Topic): Topic =
        Panache.withTransaction {
            val e = TopicMapper.toEntity(topic)
            if (e.id == null) e.id = UUID.randomUUID()
            panache.persist(e).replaceWith(e)
        }.awaitSuspending().let(TopicMapper::toDomain)

    override suspend fun update(topic: Topic): Topic =
        Panache.withTransaction<TopicEntity> {
            val e = TopicMapper.toEntity(topic)
            panache.persist(e).replaceWith(e)
        }.awaitSuspending().let(TopicMapper::toDomain)

    override suspend fun delete(id: UUID) {
        Panache.withTransaction {
            panache.deleteById(id)
        }.awaitSuspending()
    }
}