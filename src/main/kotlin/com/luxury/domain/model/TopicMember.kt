package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.*

data class TopicMember(
    val topicId: UUID,
    val userId: UUID,
    val role: TopicMemberRole,
    val addedAt: OffsetDateTime? = null
)