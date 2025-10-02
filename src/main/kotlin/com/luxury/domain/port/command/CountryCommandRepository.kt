package com.luxury.domain.port.command

import com.luxury.domain.model.Country
import java.util.UUID

interface CountryCommandRepository {
    suspend fun save(country: Country): Country
    suspend fun delete(id: UUID)
}