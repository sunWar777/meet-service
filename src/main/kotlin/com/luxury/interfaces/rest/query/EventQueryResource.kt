package com.luxury.interfaces.rest.query

import com.luxury.app.query.GetEventDetails
import com.luxury.app.query.GetPublicEvents
import com.luxury.interfaces.rest.dto.EventDto
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.*

@Path("/api/events")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Events: Read")
@SecurityRequirement(name = "bearer")
class EventQueryResource(
    private val getPublicEvents: GetPublicEvents,
    private val getEventDetails: GetEventDetails
) {

    @GET
    @Operation(summary = "Публичная лента событий")
    @APIResponse(
        responseCode = "200",
        description = "Список карточек",
        content = [Content(schema = Schema(implementation = EventDto::class))]
    )
    suspend fun page(
        @Parameter(description = "ISO-8601 стартовая дата (UTC). По умолчанию now-1d")
        @QueryParam("from") from: String?,
        @Parameter(description = "Размер страницы (1..100)") @DefaultValue("20")
        @QueryParam("limit") limit: Int,
        @Parameter(description = "Смещение (>=0)") @DefaultValue("0")
        @QueryParam("offset") offset: Int
    ) = getPublicEvents(
        from = from?.let { OffsetDateTime.parse(it) }
            ?: OffsetDateTime.now(ZoneOffset.UTC).minusDays(1),
        limit = limit.coerceIn(1, 100),
        offset = offset.coerceAtLeast(0),
        status = TODO()
    )

    @GET
    @Path("/{id}")
    @Operation(summary = "Детали события")
    @APIResponse(
        responseCode = "200",
        description = "Подробности события",
        content = [Content(schema = Schema(implementation = EventDto::class))]
    )
    @APIResponse(responseCode = "404", description = "Событие не найдено")
    suspend fun details(@PathParam("id") id: UUID) =
        getEventDetails(id) ?: throw NotFoundException("Event $id not found")
}