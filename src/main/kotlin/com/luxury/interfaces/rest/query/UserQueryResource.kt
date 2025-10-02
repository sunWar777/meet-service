package com.luxury.interfaces.rest.query

import com.luxury.app.query.GetAllUsers
import com.luxury.app.query.GetUser
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import com.luxury.interfaces.rest.dto.UserDto
import com.luxury.interfaces.rest.mapper.toDto
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.*


@Path("/api/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Users: Read")
@SecurityRequirement(name = "bearer")
class UserResource(
    private val getUser: GetUser,
    private val getAllUsers: GetAllUsers
) {

    @GET
    @Path("/{id}")
    @Operation(summary = "Получить пользователя по id")
    @APIResponse(
        responseCode = "200", description = "Ок",
        content = [Content(schema = Schema(implementation = UserDto::class))]
    )
    @APIResponse(responseCode = "404", description = "Не найден")
    suspend fun get(@PathParam("id") id: UUID) =
        getUser(id)?.toDto() ?: throw NotFoundException("User $id not found")

    @GET
    @Operation(summary = "Получить всех пользователей")
    @APIResponse(
        responseCode = "200",
        description = "Ок",
        content = [Content(schema = Schema(implementation = UserDto::class))]
    )
    suspend fun list(): List<UserDto> =
        getAllUsers().map { it.toDto() }
}