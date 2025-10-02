package com.luxury.interfaces.rest.command

import com.luxury.app.command.CreateEvent
import com.luxury.app.command.UpdateEvent
import com.luxury.domain.model.Visibility
import com.luxury.interfaces.rest.dto.request.EventCreateRequest
import com.luxury.interfaces.rest.dto.request.EventUpdateRequest
import org.eclipse.microprofile.openapi.annotations.Operation
import org.eclipse.microprofile.openapi.annotations.media.Content
import org.eclipse.microprofile.openapi.annotations.media.Schema
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import java.util.*

@Path("/api/events")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Events: Change")
@SecurityRequirement(name = "bearer")
class EventCommandResource(
    private val createEvent: CreateEvent,
    private val updateEvent: UpdateEvent
) {

    @POST
    @Operation(
        summary = "Создать событие",
        description = "Создаёт событие в статусе DRAFT. Требует organizerId, существующий в БД."
    )
    @APIResponses(
        value = [
            APIResponse(
                responseCode = "201", description = "Создано",
                content = [Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = Schema(implementation = Map::class)
                )]
            ),
            APIResponse(responseCode = "400", description = "Неверные данные"),
            APIResponse(responseCode = "401", description = "Неавторизован"),
            APIResponse(responseCode = "409", description = "FK/уникальные конфликты")
        ]
    )
    suspend fun create(
        @RequestBody(
            description = "Данные для создания события",
            required = true,
            content = [Content(schema = Schema(implementation = EventCreateRequest::class))]
        )
        @Valid req: EventCreateRequest
    ): Response {
        val created = createEvent(
            CreateEvent.Params(
                organizerId = req.organizerId,
                topicId = req.topicId,
                title = req.title,
                description = req.description,
                coverUrl = req.coverUrl,
                dateStart = req.dateStart,
                dateEnd = req.dateEnd,
                timezone = req.timezone,
                cityCode = req.cityCode,
                countryCode = req.countryCode,
                venueName = req.venueName,
                mapLat = req.mapLat,
                mapLng = req.mapLng,
                addressLine = req.addressLine,
                dressCode = req.dressCode,
                perkDrinks = req.perkDrinks,
                perkShisha = req.perkShisha,
                perkFreeEntry = req.perkFreeEntry,
                languageCode = req.languageCode,
                visibility = Visibility.valueOf(req.visibility),
            )
        )
        return Response.status(Response.Status.CREATED)
            .entity(mapOf("id" to created.id))
            .build()
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Обновить событие (partial)", description = "PATCH обновление полей события.")
    @APIResponses(
        value = [
            APIResponse(responseCode = "204", description = "Обновлено"),
            APIResponse(responseCode = "400", description = "Неверные данные"),
            APIResponse(responseCode = "401", description = "Неавторизован"),
            APIResponse(responseCode = "404", description = "Событие не найдено"),
        ]
    )
    suspend fun update(
        @PathParam("id") id: UUID,
        @RequestBody(required = true, content = [Content(schema = Schema(implementation = EventUpdateRequest::class))])
        @Valid req: EventUpdateRequest
    ): Response {
        updateEvent(
            id,
            UpdateEvent.Patch(
                title = req.title,
                description = req.description,
                coverUrl = req.coverUrl,
                dateStart = req.dateStart,
                dateEnd = req.dateEnd,
                timezone = req.timezone,
                cityCode = req.cityCode,
                countryCode = req.countryCode,
                languageCode = req.languageCode,
                venueName = req.venueName,
                mapLat = req.mapLat,
                mapLng = req.mapLng,
                addressLine = req.addressLine,
                dressCode = req.dressCode,
                perkDrinks = req.perkDrinks,
                perkShisha = req.perkShisha,
                perkFreeEntry = req.perkFreeEntry,
                visibility = req.visibility?.let { Visibility.valueOf(it) }
            )
        )
        return Response.noContent().build()
    }
}