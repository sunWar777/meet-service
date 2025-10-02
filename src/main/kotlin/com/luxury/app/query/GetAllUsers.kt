package com.luxury.app.query

import com.luxury.domain.model.User
import com.luxury.domain.port.query.UserQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject

@ApplicationScoped
class GetAllUsers @Inject constructor(
    private val repo: UserQueryRepository
) {
    suspend operator fun invoke(): List<User> =
        repo.findAll()
}