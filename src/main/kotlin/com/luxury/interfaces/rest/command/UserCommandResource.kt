package com.luxury.interfaces.rest.command

import com.luxury.app.command.CreateUser
import com.luxury.interfaces.rest.dto.request.UserCreateRequest
import com.luxury.interfaces.rest.dto.UserDto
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
import org.eclipse.microprofile.openapi.annotations.tags.Tag

@Path("/api/user")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Users: Change")
class UserCommandResource(
    private val createUser: CreateUser,
) {

    @POST
    @Operation(summary = "Создать пользователя")
    @APIResponse(
        responseCode = "201", description = "Создано",
        content = [Content(schema = Schema(implementation = UserDto::class))]
    )
    @APIResponse(responseCode = "409", description = "Email уже существует")
    suspend fun create(
        @RequestBody(required = true, content = [Content(schema = Schema(implementation = UserCreateRequest::class))])
        @Valid req: UserCreateRequest
    ): Response {
        val created = createUser(req.toParams()).toDto()
        return Response.status(Response.Status.CREATED).entity(created).build()
    }
}