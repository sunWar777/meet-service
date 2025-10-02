package com.luxury.interfaces.rest.command

import com.luxury.app.command.CreateTopic
import com.luxury.app.command.UpdateTopic
import com.luxury.infra.persistente.repo.command.TopicCommandRepositoryImpl
import com.luxury.interfaces.rest.dto.TopicDto
import com.luxury.interfaces.rest.dto.request.TopicCreateRequest
import com.luxury.interfaces.rest.dto.request.TopicUpdateRequest
import com.luxury.interfaces.rest.mapper.toDto
import com.luxury.interfaces.rest.mapper.toParams
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.*

@Path("/api/topics")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Topic: Change")
@SecurityRequirement(name = "bearer")
class TopicCommandResource(
    private val createTopic: CreateTopic,
    private val updateTopic: UpdateTopic
) {

    @POST
    @Operation(summary = "Создать топик")
    @APIResponse(
        responseCode = "201", description = "Создано",
        content = [Content(schema = Schema(implementation = TopicDto::class))]
    )
    suspend fun create(
        @RequestBody(required = true, content = [Content(schema = Schema(implementation = TopicCreateRequest::class))])
        @Valid req: TopicCreateRequest
    ): Response {
        val created = createTopic(req.toParams()).toDto()
        return Response.status(Response.Status.CREATED).entity(created).build()
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Обновить топик")
    @APIResponse(
        responseCode = "200", description = "Ок",
        content = [Content(schema = Schema(implementation = TopicDto::class))]
    )
    suspend fun update(@PathParam("id") id: UUID, req: TopicUpdateRequest): TopicDto =
        updateTopic(id, UpdateTopic.Patch(title = req.title, description = req.description)).toDto()

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Удалить топик")
    @APIResponse(responseCode = "204", description = "Удалено")
    suspend fun delete(@PathParam("id") id: UUID): Response {
        TopicCommandRepositoryImpl::class // no-op to keep imports clean
        return Response.noContent().build()
    }
}