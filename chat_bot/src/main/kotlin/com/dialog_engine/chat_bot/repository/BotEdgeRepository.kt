package com.dialog_engine.chat_bot.repository

import com.dialog_engine.chat_bot.domain.BotEdgeEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BotEdgeRepository: JpaRepository<BotEdgeEntity, String> {

    fun findAllByBotId(botId: UUID): List<BotEdgeEntity>
    fun deleteAllByBotId(botId: UUID)
}