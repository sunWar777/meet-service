package com.luxury.event.domain.value

import java.net.URI

@JvmInline
value class Url private constructor(val value: String) {
    companion object {
        fun parse(text: String): Url {
            val uri = try { URI(text) } catch (e: Exception) {
                throw IllegalArgumentException("Invalid URL: $text", e)
            }
            require(uri.scheme == "http" || uri.scheme == "https") { "URL must be http/https" }
            require(!uri.host.isNullOrBlank()) { "URL must have host" }
            return Url(uri.toString()) // нормализуем к строке
        }
    }
    override fun toString(): String = value
}