package com.luxury.event.domain.value

import java.time.ZonedDateTime

data class DateRange(val start: ZonedDateTime, val end: ZonedDateTime) {
    init { require(end.isAfter(start)) { "end must be after start" } }
}