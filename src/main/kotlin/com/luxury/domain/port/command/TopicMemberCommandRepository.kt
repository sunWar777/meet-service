package com.luxury.domain.port.command

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.model.TopicMember
import java.util.UUID

interface TopicMemberCommandRepository {
    suspend fun add(topicId: UUID, userId: UUID, role: TopicMemberRole): TopicMember
    suspend fun updateRole(topicId: UUID, userId: UUID, role: TopicMemberRole): TopicMember
    suspend fun remove(topicId: UUID, userId: UUID)
}