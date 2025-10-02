package com.luxury.interfaces.rest.query

import com.luxury.app.query.GetTopics
import com.luxury.interfaces.rest.dto.TopicDto
import com.luxury.interfaces.rest.mapper.toDto
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag

@Path("/api/topics")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Topics: Read")
@SecurityRequirement(name = "bearer")
class TopicQueryResource(
    private val getTopics: GetTopics
) {

    @GET
    @Operation(summary = "Список топиков")
    @APIResponse(
        responseCode = "200", description = "Ок",
        content = [Content(schema = Schema(implementation = TopicDto::class))]
    )
    suspend fun list(): List<TopicDto> = getTopics().map { it.toDto() }
}