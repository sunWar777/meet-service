package com.luxury.domain.model

/**
 * Возможные статусы события.
 */
enum class Status {
    DRAFT,       // черновик
    PENDING,     // отправлено на модерацию
    PUBLISHED,   // опубликовано
    REJECTED     // отклонено
}