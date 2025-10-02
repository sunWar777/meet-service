package com.luxury.app.command

import com.luxury.domain.model.User
import com.luxury.domain.model.UserRole
import com.luxury.domain.port.command.UserCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class CreateUser @Inject constructor(
    private val repo: UserCommandRepository
) {
    data class Params(
        val email: String,
        val passwordHash: String,
        val role: UserRole = UserRole.ORGANIZER,
        val isVerified: Boolean = false
    )

    suspend operator fun invoke(p: Params): User {
        val u = User(
            id = UUID.randomUUID(),
            email = p.email.lowercase(),
            passwordHash = p.passwordHash,
            role = p.role,
            isVerified = p.isVerified
        )
        return repo.save(u)
    }
}