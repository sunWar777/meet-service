package com.luxury.event.application.command.producer

import com.luxury.common.command.CommandBus
import com.luxury.common.command.impl.SimpleCommandBus
import com.luxury.event.application.command.CreateEventCommand
import com.luxury.event.application.command.RemoveEventCommand
import com.luxury.event.application.command.handlers.CreateEventHandler
import com.luxury.event.application.command.handlers.RemoveEventHandler
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces

@ApplicationScoped
class EventCommandBusProducer(
    private val createHandler: CreateEventHandler,
    private val removeHandler: RemoveEventHandler
) {
    @Produces
    fun commandBus(): CommandBus = SimpleCommandBus(
        mapOf(
            CreateEventCommand::class.java to createHandler,
            RemoveEventCommand::class.java to removeHandler
        )
    )
}