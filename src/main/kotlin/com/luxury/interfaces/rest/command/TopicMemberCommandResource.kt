package com.luxury.interfaces.rest.command

import com.luxury.app.command.AddMemberToTopic
import com.luxury.app.command.RemoveMemberFromTopic
import com.luxury.app.command.UpdateMemberRole
import com.luxury.domain.model.TopicMemberRole
import com.luxury.interfaces.rest.dto.TopicMemberDto
import com.luxury.interfaces.rest.dto.request.AddMemberRequest
import com.luxury.interfaces.rest.dto.request.UpdateMemberRoleRequest
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.*

@Path("/api/topics/{id}/members")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Topic Member: Change")
@SecurityRequirement(name = "bearer")
class TopicMemberCommandResource(
    private val addMember: AddMemberToTopic,
    private val removeMember: RemoveMemberFromTopic,
    private val updateRole: UpdateMemberRole
) {

    @POST
    @Operation(summary = "Добавить участника в топик")
    suspend fun add(
        @PathParam("id") topicId: UUID,
        req: AddMemberRequest
    ): Response {
        val role = TopicMemberRole.valueOf(req.role.uppercase())
        val saved = addMember(topicId, req.userId, role)
        return Response.status(Response.Status.CREATED)
            .entity(TopicMemberDto(saved.userId, saved.role.name))
            .build()
    }

    @PUT
    @Path("/{userId}")
    @Operation(summary = "Обновить роль участника в топике")
    suspend fun update(
        @PathParam("id") topicId: UUID,
        @PathParam("userId") userId: UUID,
        req: UpdateMemberRoleRequest
    ): Response {
        val role = TopicMemberRole.valueOf(req.role.uppercase())
        val updated = updateRole(topicId, userId, role)
        return Response.ok(TopicMemberDto(updated.userId, updated.role.name)).build()
    }

    @DELETE
    @Path("/{userId}")
    @Operation(summary = "Удалить участника из топика")
    suspend fun remove(@PathParam("id") topicId: UUID, @PathParam("userId") userId: UUID): Response {
        removeMember(topicId, userId)
        return Response.noContent().build()
    }
}