package com.luxury.event.infrastructure.persistente.mapper

import com.luxury.event.domain.model.Event
import com.luxury.event.infrastructure.persistente.entity.EventEntity
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.ReportingPolicy

@Mapper(componentModel = "cdi", unmappedTargetPolicy = ReportingPolicy.IGNORE)
interface EventMapper {
    @Mapping(source = "status", target = "status")
    fun toEntity(event: Event): EventEntity

    @Mapping(source = "status", target = "status")
    fun toDomain(eventEntity: EventEntity): Event
}
