package com.luxury.infra.persistente.repo.panace

import com.luxury.infra.persistente.entity.TopicMemberEntity
import com.luxury.infra.persistente.entity.TopicMemberId
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import java.util.*

@ApplicationScoped
class TopicMemberPanacheRepository : PanacheRepositoryBase<TopicMemberEntity, TopicMemberId> {

    suspend fun listByTopic(topicId: UUID): List<TopicMemberEntity> =
        find("topicId = ?1", topicId)
            .list<TopicMemberEntity>()
            .awaitSuspending()

    suspend fun findOne(topicId: UUID, userId: UUID): TopicMemberEntity =
        find("topicId = ?1 and userId = ?2", topicId, userId)
            .firstResult<TopicMemberEntity>()
            .awaitSuspending()
}