package com.luxury.interfaces.rest.dto

import java.util.UUID

data class OrganizerDto(
    val id: UUID,
    val userId: UUID,
    val companyName: String?,
    val contactName: String?,
    val phone: String?,
    val kycStatus: String
)