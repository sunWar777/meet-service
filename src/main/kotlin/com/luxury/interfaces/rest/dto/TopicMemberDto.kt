package com.luxury.interfaces.rest.dto

import java.util.UUID

data class TopicMemberDto(
    val userId: UUID,
    val role: String
)