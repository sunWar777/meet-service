package com.luxury.interfaces.rest.query

import com.luxury.app.query.GetAllMemberFromTopic
import com.luxury.domain.model.TopicMemberRole
import com.luxury.interfaces.rest.dto.TopicMemberDto
import com.luxury.interfaces.rest.dto.UserDto
import com.luxury.interfaces.rest.dto.request.AddMemberRequest
import com.luxury.interfaces.rest.dto.request.UpdateMemberRoleRequest
import com.luxury.interfaces.rest.mapper.toDto
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.*

@Path("/api/topics/{id}/members")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Topic Member: Read")
@SecurityRequirement(name = "bearer")
class TopicMemberQueryResource(
    private val getAllMember: GetAllMemberFromTopic
) {
    @GET
    @Path("/{id}")
    @Operation(summary = "Получить список участников по topicId")
    @APIResponse(
        responseCode = "200", description = "Ок",
        content = [Content(schema = Schema(implementation = TopicMemberDto::class))]
    )
    suspend fun get(@PathParam("id") topicId: UUID) =
        getAllMember.invoke(topicId)
}