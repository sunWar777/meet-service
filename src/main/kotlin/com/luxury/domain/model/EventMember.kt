package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.UUID

class EventMember (
    val topicId: UUID,
    val userId: UUID,
    val role: TopicMemberRole,
    val addedAt: OffsetDateTime? = null
)