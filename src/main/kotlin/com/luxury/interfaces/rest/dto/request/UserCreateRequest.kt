package com.luxury.interfaces.rest.dto.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserCreateRequest(
    @field:Email @field:NotBlank
    val email: String,
    @field:NotBlank
    val passwordHash: String,   // на проде: присылай password, а хешируй на бэке
    val role: String? = null,
    val isVerified: Boolean? = null
)