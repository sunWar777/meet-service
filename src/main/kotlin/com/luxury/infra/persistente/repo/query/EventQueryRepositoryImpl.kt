package com.luxury.infra.persistente.repo.query


import com.luxury.domain.model.Status
import com.luxury.domain.port.query.EventQueryRepository
import com.luxury.domain.model.Event
import com.luxury.infra.persistente.mapper.EventMapper.toDomainFromRow
import io.smallrye.mutiny.coroutines.awaitSuspending
import io.vertx.mutiny.sqlclient.Tuple
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.time.OffsetDateTime
import java.util.*
import io.vertx.mutiny.sqlclient.Pool

@ApplicationScoped
class EventQueryRepositoryImpl @Inject constructor(
    private val client: Pool
) : EventQueryRepository {

    override suspend fun list(
        from: OffsetDateTime,
        status: Status,
        limit: Int,
        offset: Int
    ): List<Event> {

        val rows = client.preparedQuery(
            """
        select *
        from events
        where status = $1 and date_start >= $2
        order by date_start asc
        limit $3 offset $4
        """.trimIndent()
        )
            .execute(Tuple.of(status.name, from, limit, offset))
            .awaitSuspending()

        return rows.map { row -> toDomainFromRow(row) }
    }

    override suspend fun count(
        from: OffsetDateTime,
        status: Status
    ): Long {
        val rows = client.preparedQuery(
            """
        select count(*) as c
        from events
        where status = $1 and date_start >= $2
        """.trimIndent()
        )
            .execute(Tuple.of(status.name, from))
            .awaitSuspending()

        val row = rows.firstOrNull() ?: return 0L
        return row.getLong("c")           // если count вернёт int8
        // или: row.getNumeric("c").toLong()  // на всякий случай
    }

    override suspend fun findById(id: UUID): Event? {
        val rows = client.preparedQuery(
            """
        select *
        from events e
        where e.id = $1
        """.trimIndent()
        )
            .execute(Tuple.of(id))
            .awaitSuspending()

        // если нужно "ровно один"
        return when (rows.size()) {
            0 -> null
            1 -> toDomainFromRow(rows.first())
            else -> throw IllegalStateException("Expected one event with id=$id, but got ${rows.size()}")
        }
    }
}