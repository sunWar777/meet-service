package com.luxury.event.infrastructure.config

import com.luxury.common.command.CommandBus
import com.luxury.common.command.impl.SimpleCommandBus
import com.luxury.event.application.command.model.CreateEventCommand
import com.luxury.event.application.command.model.RemoveEventCommand
import com.luxury.event.application.command.handlers.CreateEventHandler
import com.luxury.event.application.command.handlers.RemoveEventHandler
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces
import jakarta.inject.Singleton

@ApplicationScoped
class EventCommandBusProducer(
    private val createHandler: CreateEventHandler,
    private val removeHandler: RemoveEventHandler
) {
    @Produces
    @Singleton
    fun commandBus(): CommandBus =
        SimpleCommandBus.Builder()
            .register(CreateEventCommand::class.java, createHandler)
            .register(RemoveEventCommand::class.java, removeHandler)
            .build()
}