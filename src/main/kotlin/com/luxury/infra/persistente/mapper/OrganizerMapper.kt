package com.luxury.infra.persistente.mapper

import com.luxury.domain.model.KycStatus
import com.luxury.domain.model.Organizer
import com.luxury.infra.persistente.entity.OrganizerEntity

object OrganizerMapper {
    fun toDomain(e: OrganizerEntity): Organizer = Organizer(
        id = requireNotNull(e.id),
        userId = e.userId,
        companyName = e.companyName,
        contactName = e.contactName,
        phone = e.phone,
        kycStatus = KycStatus.valueOf(e.kycStatus)
    )

    fun toEntity(d: Organizer): OrganizerEntity = OrganizerEntity().apply {
        id = d.id
        userId = d.userId
        companyName = d.companyName
        contactName = d.contactName
        phone = d.phone
        kycStatus = d.kycStatus.name
    }
}