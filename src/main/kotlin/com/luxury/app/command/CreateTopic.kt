package com.luxury.app.command


import com.luxury.domain.model.Topic
import com.luxury.domain.port.command.TopicCommandRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.*

@ApplicationScoped
class CreateTopic @Inject constructor(
    private val repo: TopicCommandRepository,
) {
    data class Params(val title: String, val description: String?)

    suspend operator fun invoke(p: Params): Topic {
        return repo.save(
            Topic(id = UUID.randomUUID(), title = p.title, description = p.description)
        )
    }
}