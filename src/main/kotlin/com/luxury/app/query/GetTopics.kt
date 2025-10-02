package com.luxury.app.query

import com.luxury.domain.port.query.TopicQueryRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject

@ApplicationScoped
class GetTopics @Inject constructor(
    private val repo: TopicQueryRepository
) {
    suspend operator fun invoke() = repo.listAll()
}