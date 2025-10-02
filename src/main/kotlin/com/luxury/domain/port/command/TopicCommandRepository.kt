package com.luxury.domain.port.command

import com.luxury.domain.model.Topic
import java.util.*

interface TopicCommandRepository {
    suspend fun save(topic: Topic): Topic
    suspend fun update(topic: Topic): Topic
    suspend fun delete(id: UUID)
}