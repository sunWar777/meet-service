package com.luxury.app.command

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.port.query.TopicMemberQueryRepository
import io.quarkus.security.ForbiddenException
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
class EnsureTopicAdmin @Inject constructor(
    private val queries: TopicMemberQueryRepository
) {
    suspend operator fun invoke(topicId: UUID, actorUserId: UUID) {
        val role = queries.getRole(topicId, actorUserId)
            ?: throw ForbiddenException("No access to topic") as Throwable
        if (role != TopicMemberRole.ADMIN) throw ForbiddenException("Only topic ADMIN can do this") as Throwable
    }
}