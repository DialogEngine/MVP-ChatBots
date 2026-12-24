package com.dialog_engine.chat_bot.repository

import com.dialog_engine.chat_bot.domain.BotEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BotRepository: JpaRepository<BotEntity, UUID> {

}