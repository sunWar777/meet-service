package com.luxury.domain.model

import java.util.*

data class Organizer(
    val id: UUID,
    val userId: UUID,
    val companyName: String?,
    val contactName: String?,
    val phone: String?,
    val kycStatus: KycStatus
)