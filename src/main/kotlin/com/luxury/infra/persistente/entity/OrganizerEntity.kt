package com.luxury.infra.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.*
import java.util.*


@Entity
@Table(name = "organizers")
class OrganizerEntity : PanacheEntityBase() {
    @Id
    var id: UUID? = null

    @Column(name = "user_id", nullable = false)
    lateinit var userId: UUID

    @Column(name = "company_name")
    var companyName: String? = null

    @Column(name = "contact_name")
    var contactName: String? = null

    var phone: String? = null

    @Column(name = "kyc_status", nullable = false)
    lateinit var kycStatus: String
}