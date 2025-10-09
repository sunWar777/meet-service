package com.luxury.common.command.impl

import com.luxury.common.command.Command
import com.luxury.common.command.CommandBus
import com.luxury.common.command.CommandHandler
import com.luxury.common.error.NoHandlerException

class SimpleCommandBus private constructor(
    private val routes: Map<Class<out Command<*>>, (Command<*>) -> Any?>
) : CommandBus {

    class Builder {
        private val routes = LinkedHashMap<Class<out Command<*>>, (Command<*>) -> Any?>()

        fun <C : Command<R>, R> register(
            type: Class<C>,
            handler: CommandHandler<C, R>
        ) = apply {
            routes[type] = { cmd ->
                @Suppress("UNCHECKED_CAST")
                handler.handle(cmd as C)   // безопасно при корректной регистрации
            }
        }

        fun build() = SimpleCommandBus(routes.toMap())
    }

    override fun <C : Command<R>, R> execute(command: C): R {
        val f = routes[command.javaClass]
            ?: throw NoHandlerException(command.javaClass)  // <-- вот так
        @Suppress("UNCHECKED_CAST")
        return f(command) as R
    }
}
