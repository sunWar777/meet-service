package com.luxury.common.error

import java.time.OffsetDateTime

data class ApiError(
    val id: String,                 // корреляционный id ошибки (UUID)
    val status: Int,                // HTTP статус
    val code: String,               // машинный код (например, VALIDATION_ERROR, FK_VIOLATION)
    val message: String,            // человекочитаемое сообщение
    val errors: List<FieldError> = emptyList(), // детализация по полям (опционально)
    val timestamp: OffsetDateTime = OffsetDateTime.now()
)

data class FieldError(
    val field: String,
    val error: String
)