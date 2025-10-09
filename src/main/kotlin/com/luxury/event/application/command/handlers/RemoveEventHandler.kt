package com.luxury.event.application.command.handlers

import com.luxury.common.command.CommandHandler
import com.luxury.event.application.command.model.RemoveEventCommand
import com.luxury.event.domain.port.EventRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class RemoveEventHandler(private val repo: EventRepository) : CommandHandler<RemoveEventCommand, UUID> {
    override fun handle(command: RemoveEventCommand): UUID {
        TODO("Not yet implemented")
    }

}