package com.dialog_engine.chat_bot.repository

import com.dialog_engine.chat_bot.domain.BotNodeEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BotNodeRepository: JpaRepository<BotNodeEntity, String> {
    fun findAllByBotId(botId: UUID): List<BotNodeEntity>
    fun deleteAllByBotId(botId: UUID)
}