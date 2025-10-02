package com.luxury.app.command

import com.luxury.domain.model.KycStatus
import com.luxury.domain.model.Organizer
import com.luxury.domain.port.command.OrganizerCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class CreateOrganizer(
    private val repo: OrganizerCommandRepository
) {
    suspend operator fun invoke(p: Params): Organizer {
        val o = Organizer(
            id = p.id ?: UUID.randomUUID(),
            userId = p.userId,
            companyName = p.companyName,
            contactName = p.contactName,
            phone = p.phone,
            kycStatus = p.kycStatus ?: KycStatus.NONE
        )
        return repo.save(o)
    }

    data class Params(
        val userId: UUID,
        val companyName: String?,
        val contactName: String?,
        val phone: String?,
        val kycStatus: KycStatus? = null,
        val id: UUID? = null
    )
}