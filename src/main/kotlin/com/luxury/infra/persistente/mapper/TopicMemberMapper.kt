package com.luxury.infra.persistente.mapper

import com.luxury.domain.model.TopicMemberRole
import com.luxury.domain.model.TopicMember
import com.luxury.infra.persistente.entity.TopicMemberEntity

object TopicMemberMapper {
    fun toDomain(e: TopicMemberEntity) = TopicMember(
        topicId = requireNotNull(e.topicId),
        userId = requireNotNull(e.userId),
        role = TopicMemberRole.valueOf(e.role),
        addedAt = e.addedAt
    )
}