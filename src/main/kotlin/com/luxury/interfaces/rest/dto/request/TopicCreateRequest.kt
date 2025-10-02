package com.luxury.interfaces.rest.dto.request


data class TopicCreateRequest(
    val slug: String,
    val title: String,
    val description: String?
)