package com.luxury.interfaces.rest.command


import com.luxury.app.command.CreateOrganizer
import com.luxury.interfaces.rest.dto.request.OrganizerCreateRequest
import com.luxury.interfaces.rest.dto.OrganizerDto
import com.luxury.interfaces.rest.mapper.toDto
import com.luxury.interfaces.rest.mapper.toParams
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import jakarta.inject.Inject
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.tags.Tag

@Path("/api/organizers")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Organizers: Change")
@SecurityRequirement(name = "bearer")
class OrganizerCommandResource @Inject constructor(
    private val createOrganizer: CreateOrganizer
) {
    @POST
    @Operation(summary = "Создать профиль организатора")
    @APIResponse(
        responseCode = "201", description = "Создано",
        content = [Content(schema = Schema(implementation = OrganizerDto::class))]
    )
    @APIResponse(responseCode = "400", description = "Неверные данные")
    suspend fun create(
        @RequestBody(
            required = true,
            content = [Content(schema = Schema(implementation = OrganizerCreateRequest::class))]
        )
        @Valid req: OrganizerCreateRequest
    ): Response {
        val created = createOrganizer(req.toParams())
        return Response.status(Response.Status.CREATED).entity(created.toDto()).build()
    }
}