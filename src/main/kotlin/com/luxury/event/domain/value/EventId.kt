package com.luxury.event.domain.value

import java.util.UUID

@JvmInline
value class EventId private constructor(val value: UUID) {
    companion object {
        fun new(): EventId = EventId(UUID.randomUUID())
        fun from(uuid: UUID): EventId = EventId(uuid)
        fun parse(text: String): EventId = EventId(UUID.fromString(text))
    }

    override fun toString(): String = value.toString()
}