package com.luxury.event.application.command.handlers

import com.luxury.common.command.CommandHandler
import com.luxury.event.application.command.model.CreateEventCommand
import com.luxury.event.domain.port.EventRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class CreateEventHandler(private val repo: EventRepository): CommandHandler<CreateEventCommand, UUID> {
    override fun handle(command: CreateEventCommand): UUID {
        require(repo.findBySlug(command.slug) == null) { "slug already exists" }
        TODO("Not yet implemented")
    }

}