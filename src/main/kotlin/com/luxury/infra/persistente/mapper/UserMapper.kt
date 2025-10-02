package com.luxury.infra.persistente.mapper

import com.luxury.domain.model.User
import com.luxury.domain.model.UserRole
import com.luxury.infra.persistente.entity.UserEntity

object UserMapper {
    fun toDomain(e: UserEntity): User = User(
        id = requireNotNull(e.id),
        email = e.email,
        passwordHash = e.passwordHash,
        role = UserRole.valueOf(e.role),
        isVerified = e.isVerified,
        createdAt = e.createdAt,
        lastLogin = e.lastLogin
    )

    fun toEntity(d: User): UserEntity = UserEntity().apply {
        id = d.id
        email = d.email
        passwordHash = d.passwordHash
        role = d.role.name
        isVerified = d.isVerified
        createdAt = d.createdAt
        lastLogin = d.lastLogin
    }
}