package com.luxury.infra.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.OffsetDateTime
import java.util.*


@Entity
@Table(name = "users")
class UserEntity : PanacheEntityBase() {
    @Id
    var id: UUID? = null

    @Column(nullable = false, unique = true, length = 190)
    lateinit var email: String

    @Column(name = "password_hash", nullable = false, columnDefinition = "text")
    lateinit var passwordHash: String

    @Column(nullable = false, length = 32)
    lateinit var role: String

    @Column(name = "is_verified", nullable = false)
    var isVerified: Boolean = false

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    var createdAt: OffsetDateTime? = null

    @Column(name = "last_login")
    var lastLogin: OffsetDateTime? = null
}