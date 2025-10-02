package com.luxury.interfaces.rest.mapper

import com.luxury.app.command.CreateTopic
import com.luxury.domain.model.Topic
import com.luxury.interfaces.rest.dto.TopicDto
import com.luxury.interfaces.rest.dto.request.TopicCreateRequest

fun TopicCreateRequest.toParams() = CreateTopic.Params( title = title, description = description)
fun Topic.toDto() = TopicDto(id = id, title = title, description = description)