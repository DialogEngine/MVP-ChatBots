package com.dialog_engine.chat_bot.domain

import jakarta.persistence.*

@Entity
@Table(name = "bot_edges")
class BotEdgeEntity {
    @Id
    val id: String

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bot_id", nullable = false)
    val bot: BotEntity

    @Column(name = "source_node_id", nullable = false)
    var sourceNodeId: String
    @Column(name = "target_node_id", nullable = false)
    var targetNodeId: String

    @Column(name = "source_handle", length = 100)
    var sourceHandle: String? = null
    @Column(name= "condition_label")
    var conditionLabel: String? = null
}