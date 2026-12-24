package com.dialog_engine.chat_bot.domain

import jakarta.persistence.*
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(name = "bots")
class BotEntity {

    @Id
    val id: UUID = UUID.randomUUID()

    @Column(nullable = false)
    var name: String

    @Column(columnDefinition = "TEXT")
    var description: String? = null

    @Column(name = "created_at", updatable = false)
    val createdAt: OffsetDateTime = OffsetDateTime.now()

}