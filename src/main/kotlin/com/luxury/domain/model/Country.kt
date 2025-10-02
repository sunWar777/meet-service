package com.luxury.domain.model


import java.time.OffsetDateTime
import java.util.UUID

data class Country(
    val id: UUID,
    val code: String,          // ISO-3166-1 alpha-2, напр. "AE"
    val name: String,          // English name, напр. "United Arab Emirates"
    val createdAt: OffsetDateTime? = null,
    val updatedAt: OffsetDateTime? = null
)