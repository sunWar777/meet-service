package com.luxury.event.domain.value

@JvmInline
value class Slug(val value: String) {
    init { require(value.matches(Regex("[a-z0-9]+(?:-[a-z0-9]+)*"))) }
    override fun toString() = value
}