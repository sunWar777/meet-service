package com.luxury.domain.port.command

import com.luxury.domain.model.Language
import java.util.UUID

interface LanguageCommandRepository {
    suspend fun save(language: Language): Language
    suspend fun delete(id: UUID)
}