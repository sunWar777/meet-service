package com.luxury.infra.persistente.repo.panace

import com.luxury.infra.persistente.entity.OrganizerEntity
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class OrganizerPanacheRepository : PanacheRepositoryBase<OrganizerEntity, UUID>