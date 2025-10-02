package com.luxury.infra.persistente.repo.command

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.model.TopicMember
import com.luxury.domain.port.command.TopicMemberCommandRepository
import com.luxury.infra.persistente.entity.TopicMemberEntity
import com.luxury.infra.persistente.mapper.TopicMemberMapper
import com.luxury.infra.persistente.repo.panace.TopicMemberPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class TopicMemberCommandRepositoryImpl @Inject constructor(
    private val panache: TopicMemberPanacheRepository
) : TopicMemberCommandRepository {

    override suspend fun add(topicId: UUID, userId: UUID, role: TopicMemberRole): TopicMember =
        Panache.withTransaction {
            val e = TopicMemberEntity().apply {
                this.topicId = topicId; this.userId = userId; this.role = role.name
            }
            panache.persist(e).replaceWith(e)
        }.awaitSuspending().let(TopicMemberMapper::toDomain)

    override suspend fun updateRole(topicId: UUID, userId: UUID, role: TopicMemberRole): TopicMember {
        val e = panache.findOne(topicId, userId)
        e.role = role.name
        return panache.persist(e).replaceWith(e).awaitSuspending().let(TopicMemberMapper::toDomain)
    }

    override suspend fun remove(topicId: UUID, userId: UUID) {
        Panache.withTransaction { panache.delete("topicId = ?1 and userId = ?2", topicId, userId) }
            .awaitSuspending()
    }
}