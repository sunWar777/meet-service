package com.luxury.app.query

import com.luxury.domain.model.TopicMember
import com.luxury.domain.port.query.TopicMemberQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
open class GetAllMemberFromTopic @Inject constructor(
    private val repo: TopicMemberQueryRepository
) {
    suspend operator fun invoke(topicId: UUID): List<TopicMember> =
        repo.listMembers(topicId)
}