package com.luxury.interfaces.rest.dto.request

import jakarta.validation.constraints.NotNull
import java.util.UUID

data class OrganizerCreateRequest(
    @field:NotNull
    val userId: UUID,
    val companyName: String? = null,
    val contactName: String? = null,
    val phone: String? = null,
    val kycStatus: String? = null   // "NONE" | "PENDING" | "APPROVED" | "REJECTED"
)