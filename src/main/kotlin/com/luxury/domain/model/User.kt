package com.luxury.domain.model

import java.time.OffsetDateTime
import java.util.*

data class User(
    val id: UUID,
    val email: String,
    val passwordHash: String,
    val role: UserRole = UserRole.ORGANIZER,
    val isVerified: Boolean = false,
    val createdAt: OffsetDateTime? = null,
    val lastLogin: OffsetDateTime? = null
)