package com.luxury.app.command

import com.luxury.domain.port.command.TopicCommandRepository
import com.luxury.domain.port.query.TopicQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import jakarta.ws.rs.NotFoundException
import java.util.*

@ApplicationScoped
class UpdateTopic @Inject constructor(
    private val queries: TopicQueryRepository,
    private val repo: TopicCommandRepository
) {
    data class Patch(val title: String?, val description: String?)

    suspend operator fun invoke(id: UUID, p: Patch) =
        queries.findById(id)?.let { cur ->
            repo.update(
                cur.copy(
                    title = p.title ?: cur.title,
                    description = p.description ?: cur.description
                )
            )
        } ?: throw NotFoundException("Topic $id not found")
}