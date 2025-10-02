package com.luxury.infra.persistente.repo.command

import com.luxury.domain.model.User
import com.luxury.domain.port.command.UserCommandRepository
import com.luxury.infra.persistente.entity.UserEntity
import com.luxury.infra.persistente.mapper.UserMapper
import com.luxury.infra.persistente.repo.panace.UserPanacheRepository
import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject

@ApplicationScoped
class UserCommandRepositoryImpl @Inject constructor(
    private val panache: UserPanacheRepository
) : UserCommandRepository {

    override suspend fun save(user: User): User =
        Panache.withTransaction {
            val e: UserEntity = UserMapper.toEntity(user)
            panache.persist(e).replaceWith(e)
        }.awaitSuspending().let(UserMapper::toDomain)
}