package com.luxury.infra.persistente.repo.query

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.model.TopicMember
import com.luxury.domain.port.query.TopicMemberQueryRepository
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
) : TopicMemberQueryRepository {

    override suspend fun listMembers(topicId: UUID): List<TopicMember> =
        panache.listByTopic(topicId).map(TopicMemberMapper::toDomain)

    override suspend fun getRole(topicId: UUID, userId: UUID) =
        panache.findOne(topicId, userId).role.let { TopicMemberRole.valueOf(it) }


    override suspend fun listTopicsForUser(userId: UUID): List<UUID> =
        Panache.withSession { panache.find("userId = ?1", userId).project(TopicIdOnly::class.java).list<TopicIdOnly>() }
            .awaitSuspending().map { it.topicId }
}

data class TopicIdOnly(val topicId: UUID)