package com.luxury.app.command

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.port.command.TopicMemberCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*


@ApplicationScoped
class UpdateMemberRole @Inject constructor(
    private val repo: TopicMemberCommandRepository
) {
    suspend operator fun invoke(topicId: UUID, userId: UUID, role: TopicMemberRole) =
        repo.updateRole(topicId, userId, role)
}