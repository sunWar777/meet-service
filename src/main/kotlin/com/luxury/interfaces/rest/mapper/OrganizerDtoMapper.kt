package com.luxury.interfaces.rest.mapper

import com.luxury.app.command.CreateOrganizer
import com.luxury.domain.model.KycStatus
import com.luxury.domain.model.Organizer
import com.luxury.interfaces.rest.dto.request.OrganizerCreateRequest
import com.luxury.interfaces.rest.dto.OrganizerDto

private fun String.toKycOrNull() = try {
    KycStatus.valueOf(this.uppercase())
} catch (_: Exception) {
    null
}

fun OrganizerCreateRequest.toParams(): CreateOrganizer.Params =
    CreateOrganizer.Params(
        userId = userId,
        companyName = companyName,
        contactName = contactName,
        phone = phone,
        kycStatus = kycStatus?.toKycOrNull()
    )

fun Organizer.toDto() = OrganizerDto(
    id = id,
    userId = userId,
    companyName = companyName,
    contactName = contactName,
    phone = phone,
    kycStatus = kycStatus.name
)