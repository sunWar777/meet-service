package com.luxury.domain.port.query

import com.luxury.domain.model.Topic
import java.util.UUID

interface TopicQueryRepository {
    suspend fun findById(id: UUID): Topic?
    suspend fun findBySlug(slug: String): Topic?
    suspend fun listAll(): List<Topic>
}