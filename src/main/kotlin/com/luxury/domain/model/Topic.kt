package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.*

data class Topic(
    val id: UUID,
    val title: String,
    val description: String?,
    val createdAt: OffsetDateTime? = null,
    val updatedAt: OffsetDateTime? = null
)