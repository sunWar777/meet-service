package com.luxury.common.command.impl

import com.luxury.common.command.Command
import com.luxury.common.command.CommandBus
import com.luxury.common.command.CommandHandler

class SimpleCommandBus(
    private val handlers: Map<Class<*>, CommandHandler<*, *>>
) : CommandBus {

    @Suppress("UNCHECKED_CAST")
    override fun <C : Command<R>, R> execute(command: C): R {
        val handler = handlers[command.javaClass]
            ?: error("No handler for ${command.javaClass.name}")
        return (handler as CommandHandler<C, R>).handle(command)
    }
}
