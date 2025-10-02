package com.luxury.app.query

import com.luxury.domain.port.query.UserQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class GetUser @Inject constructor(
    private val repo: UserQueryRepository
) {
    suspend operator fun invoke(id: UUID) = repo.findById(id)
}