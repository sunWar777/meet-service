package com.luxury.infra.persistente.repo.query

import com.luxury.domain.model.Topic
import com.luxury.domain.port.query.TopicQueryRepository
import com.luxury.infra.persistente.entity.TopicEntity
import com.luxury.infra.persistente.mapper.TopicMapper
import com.luxury.infra.persistente.repo.panace.TopicPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
class TopicQueryRepositoryImpl @Inject constructor(
    private val panache: TopicPanacheRepository
) : TopicQueryRepository {

    override suspend fun findById(id: UUID): Topic? =
        Panache.withSession { panache.findById(id) }
            .awaitSuspending()?.let(TopicMapper::toDomain)

    override suspend fun findBySlug(slug: String): Topic? =
        Panache.withSession { panache.find("slug = ?1", slug).firstResult<TopicEntity>() }
            .awaitSuspending()?.let(TopicMapper::toDomain)

    override suspend fun listAll(): List<Topic> =
        Panache.withSession { panache.listAll() }
            .awaitSuspending().map(TopicMapper::toDomain)
}