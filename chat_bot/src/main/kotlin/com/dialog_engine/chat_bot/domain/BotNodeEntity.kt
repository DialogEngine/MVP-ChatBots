package com.dialog_engine.chat_bot.domain

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "bot_nodes")
class BotNodeEntity {

    @Id
    val id: String

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bot_id", nullable = false)
    val bot: BotEntity

    @Column(nullable = false, length = 50)
    var type: String

    @Column(name = "position_x", nullable = false)
    var positionX: Double

    @Column(name = "position_y", nullable = false)
    var positionY: Double

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    var data: Map<String, Any> = emptyMap()
}