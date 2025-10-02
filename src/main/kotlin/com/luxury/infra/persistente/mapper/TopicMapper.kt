package com.luxury.infra.persistente.mapper

import com.luxury.domain.model.Topic
import com.luxury.infra.persistente.entity.TopicEntity

object TopicMapper {
    fun toDomain(e: TopicEntity) = Topic(
        id = requireNotNull(e.id),
        title = e.title,
        description = e.description,
        createdAt = e.createdAt,
        updatedAt = e.updatedAt
    )

    fun toEntity(d: Topic) = TopicEntity().apply {
        id = d.id
        title = d.title
        description = d.description
        createdAt = d.createdAt
        updatedAt = d.updatedAt
    }
}