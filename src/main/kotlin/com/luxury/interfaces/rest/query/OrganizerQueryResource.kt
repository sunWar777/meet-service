package com.luxury.interfaces.rest.query

import com.luxury.app.query.GetOrganizer
import com.luxury.interfaces.rest.dto.OrganizerDto
import com.luxury.interfaces.rest.mapper.toDto
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import java.util.*
import jakarta.inject.Inject
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag


@Path("/api/organizers")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Organizers: Read")
@SecurityRequirement(name = "bearer")
class OrganizerQueryResource @Inject constructor(
    private val getOrganizer: GetOrganizer
) {
    @GET
    @Path("/{id}")
    @Operation(summary = "Получить организатора по id")
    @APIResponse(
        responseCode = "200",
        description = "Профиль организатора",
        content = [Content(schema = Schema(implementation = OrganizerDto::class))]
    )
    @APIResponse(responseCode = "404", description = "Не найден")
    suspend fun get(@PathParam("id") id: UUID) =
        getOrganizer(id)?.toDto() ?: throw NotFoundException("Organizer $id not found")
}