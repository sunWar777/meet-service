package com.luxury.domain.port.query

import com.luxury.domain.model.User
import java.util.*

interface UserQueryRepository {
    suspend fun findById(id: UUID): User?
    suspend fun findByEmail(email: String): User?
    suspend fun existsByEmail(email: String): Boolean
    suspend fun findAll(): List<User>
}