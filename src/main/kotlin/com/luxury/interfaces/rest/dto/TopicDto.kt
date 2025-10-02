package com.luxury.interfaces.rest.dto

import java.util.UUID


data class TopicDto(
    val id: UUID,
    val title: String,
    val description: String?
)