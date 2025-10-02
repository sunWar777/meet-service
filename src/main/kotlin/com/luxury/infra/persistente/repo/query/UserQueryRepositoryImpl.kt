package com.luxury.infra.persistente.repo.query

import com.luxury.domain.model.User
import com.luxury.domain.port.query.UserQueryRepository
import com.luxury.infra.persistente.entity.UserEntity
import com.luxury.infra.persistente.mapper.UserMapper
import com.luxury.infra.persistente.repo.panace.UserPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class UserQueryRepositoryImpl @Inject constructor(
    private val panache: UserPanacheRepository
) : UserQueryRepository {

    override suspend fun findById(id: UUID): User? =
        Panache.withSession { panache.findById(id) }
            .awaitSuspending()?.let(UserMapper::toDomain)

    override suspend fun findByEmail(email: String): User? =
        Panache.withSession { panache.find("email = ?1", email).firstResult<UserEntity>() }
            .awaitSuspending()?.let(UserMapper::toDomain)

    override suspend fun existsByEmail(email: String): Boolean =
        Panache.withSession {
            panache.count("email = ?1", email)
        }.awaitSuspending() > 0

    override suspend fun findAll(): List<User> =
        Panache.withSession {
            panache.listAll()
        }.awaitSuspending().map(UserMapper::toDomain)
}