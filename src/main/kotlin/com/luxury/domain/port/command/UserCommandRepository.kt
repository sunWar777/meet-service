package com.luxury.domain.port.command

import com.luxury.domain.model.User

interface UserCommandRepository {
    suspend fun save(user: User): User
}