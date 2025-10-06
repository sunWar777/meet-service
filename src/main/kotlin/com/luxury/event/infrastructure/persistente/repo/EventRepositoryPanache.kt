package com.luxury.event.infrastructure.persistente.repo

import com.luxury.event.infrastructure.persistente.entity.EventEntity
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class EventRepositoryPanache :  PanacheRepositoryBase<EventEntity, UUID>
