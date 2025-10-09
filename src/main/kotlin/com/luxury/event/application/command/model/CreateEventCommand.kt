package com.luxury.event.application.command.model

import com.luxury.common.command.Command
import java.net.URI
import java.time.OffsetDateTime
import java.util.UUID

data class CreateEventCommand(
    val slug: String,
    val title: Map<String, String>,
    val description: Map<String, String>?,
    val category: String?,
    val dressCode: String?,
    val startAt: OffsetDateTime,
    val timeZone: String,
    val durationMinutes: Int,
    val venueAddress: String?,
    val city: String,
    val country: String,
    val mapsUrl: URI?,
    val instagramUrl: URI?,
    val contactsPhone: String?,
    val contactsEmail: String?
) : Command<UUID>