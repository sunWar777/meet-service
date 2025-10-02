package com.luxury.domain.port.query

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.model.TopicMember
import java.util.*

interface TopicMemberQueryRepository {
    suspend fun listMembers(topicId: UUID): List<TopicMember>
    suspend fun getRole(topicId: UUID, userId: UUID): TopicMemberRole?
    suspend fun listTopicsForUser(userId: UUID): List<UUID>
}