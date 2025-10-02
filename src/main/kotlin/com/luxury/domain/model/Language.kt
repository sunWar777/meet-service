package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.UUID

data class Language(
    val id: UUID,
    val code: String,          // ISO-639-1, напр. "ru"
    val name: String,          // Russian
    val createdAt: OffsetDateTime? = null,
    val updatedAt: OffsetDateTime? = null
)