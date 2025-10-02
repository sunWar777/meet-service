package com.luxury.interfaces.rest.dto

import java.time.OffsetDateTime
import java.util.*

data class UserDto(
    val id: UUID,
    val email: String,
    val role: String,
    val isVerified: Boolean,
    val createdAt: OffsetDateTime?,
    val lastLogin: OffsetDateTime?
)