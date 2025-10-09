package com.luxury.event.interfaces.rest.mapper

import com.luxury.api.model.CreateEventRequest
import com.luxury.event.application.command.model.CreateEventCommand
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import org.mapstruct.Mapper
import org.mapstruct.ReportingPolicy

@Mapper(componentModel = "cdi", unmappedTargetPolicy = ReportingPolicy.IGNORE)
interface EventMapper {
    fun toCreateEventCommand(event: @Valid @NotNull CreateEventRequest?): CreateEventCommand
}
