package com.luxury.infra.persistente.repo.panace

import com.luxury.infra.persistente.entity.UserEntity
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase
import jakarta.enterprise.context.ApplicationScoped
import java.util.*

@ApplicationScoped
class UserPanacheRepository : PanacheRepositoryBase<UserEntity, UUID>