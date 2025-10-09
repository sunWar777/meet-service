package com.luxury

import com.luxury.common.command.Command
import com.luxury.common.command.CommandHandler
import com.luxury.common.command.impl.SimpleCommandBus
import com.luxury.common.error.NoHandlerException
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.concurrent.atomic.AtomicInteger


// Команды и хендлеры для тестов
data class SumCommand(val a: Int, val b: Int) : Command<Int>
class SumHandler : CommandHandler<SumCommand, Int> {
    override fun handle(command: SumCommand): Int = command.a + command.b
}

data class UppercaseCommand(val text: String) : Command<String>
class UppercaseHandler : CommandHandler<UppercaseCommand, String> {
    override fun handle(command: UppercaseCommand): String = command.text.uppercase()
}

class SimpleCommandBusTest {

    @Test
    fun `executes matching handler and returns result`() {
        val bus = SimpleCommandBus.Builder()
            .register(SumCommand::class.java, SumHandler())
            .build()

        val result = bus.execute(SumCommand(2, 3))

        assertEquals(5, result)
    }

    @Test
    fun `supports multiple command types`() {
        val bus = SimpleCommandBus.Builder()
            .register(SumCommand::class.java, SumHandler())
            .register(UppercaseCommand::class.java, UppercaseHandler())
            .build()

        val sum = bus.execute(SumCommand(7, 8))
        val up  = bus.execute(UppercaseCommand("ok"))

        assertEquals(15, sum)
        assertEquals("OK", up)
    }

    @Test
    fun `throws NoHandlerException when no handler registered`() {
        val bus = SimpleCommandBus.Builder().build()

        val ex = assertThrows<NoHandlerException> {
            bus.execute(SumCommand(1, 1))
        }
        assertTrue(ex.message!!.contains("No handler for"))
    }

    @Test
    fun `builder produces immutable routes snapshot`() {
        val builder = SimpleCommandBus.Builder()
            .register(SumCommand::class.java, SumHandler())

        val bus = builder.build()

        // Дорегистрируем в билдере другой хендлер уже после build()
        builder.register(UppercaseCommand::class.java, UppercaseHandler())

        // bus не видит позднюю регистрацию — у него свой snapshot
        assertThrows<NoHandlerException> {
            bus.execute(UppercaseCommand("late"))
        }
    }

    @Test
    fun `registration mismatch fails fast with ClassCastException`() {
        // Принудительно нарушим контракт: регистрируем неверный хендлер под типом команды.
        // Компилятор пропустит из-за стирания дженериков, падение будет при execute().
        @Suppress("UNCHECKED_CAST")
        val wrongHandler = UppercaseHandler() as CommandHandler<SumCommand, Int>

        val bus = SimpleCommandBus.Builder()
            .register(SumCommand::class.java, wrongHandler)
            .build()

        assertThrows<ClassCastException> {
            bus.execute(SumCommand(1, 2))
        }
    }

    @Test
    fun `handlers can be stateful and invoked multiple times`() {
        class CountingHandler : CommandHandler<SumCommand, Int> {
            val calls = AtomicInteger(0)
            override fun handle(command: SumCommand): Int {
                calls.incrementAndGet()
                return command.a + command.b
            }
        }

        val h = CountingHandler()
        val bus = SimpleCommandBus.Builder()
            .register(SumCommand::class.java, h)
            .build()

        repeat(3) { bus.execute(SumCommand(1, 1)) }

        assertEquals(3, h.calls.get())
    }
}