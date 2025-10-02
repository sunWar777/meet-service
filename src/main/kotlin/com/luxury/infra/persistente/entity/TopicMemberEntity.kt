package com.luxury.infra.persistente.entity

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase
import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "topic_members")
@IdClass(TopicMemberId::class)
class TopicMemberEntity : PanacheEntityBase() {
    @Id
    @Column(name = "topic_id")
    var topicId: UUID? = null
    @Id
    @Column(name = "user_id")
    var userId: UUID? = null

    @Column(nullable = false, length = 16)
    var role: String = "VIEWER"

    @CreationTimestamp
    @Column(name = "added_at", nullable = false, updatable = false)
    var addedAt: OffsetDateTime? = null
}

data class TopicMemberId(var topicId: UUID? = null, var userId: UUID? = null) : java.io.Serializable