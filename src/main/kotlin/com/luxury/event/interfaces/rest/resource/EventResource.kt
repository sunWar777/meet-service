package com.luxury.event.interfaces.rest.resource

import com.luxury.api.EventsApi
import com.luxury.api.model.CreateEventRequest
import com.luxury.api.model.EventResponse
import com.luxury.common.command.CommandBus
import com.luxury.event.interfaces.rest.mapper.EventMapper
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.UUID

@ApplicationScoped
@Path("/api/events")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Events")
class EventResource @Inject constructor(
    private val commandBus: CommandBus,
    private val mapper: EventMapper
) : EventsApi {
    override fun createEvent(createEventRequest: @Valid @NotNull CreateEventRequest?): EventResponse? {
        commandBus.execute((mapper.toCreateEventCommand(createEventRequest)))
        TODO("Not yet implemented")
    }

    override fun deleteEvent(id: UUID?) {
        TODO("Not yet implemented")
    }

    override fun getEventById(id: UUID?): EventResponse? {
        TODO("Not yet implemented")
    }
}