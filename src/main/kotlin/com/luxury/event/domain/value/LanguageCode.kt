package com.luxury.event.domain.value

@JvmInline
value class LanguageCode private constructor(val value: String) {
    companion object {
        private val REGEX = Regex("^[a-z]{2}(-[A-Z]{2})?$") // ru, en, en-US, ru-RU
        fun of(code: String): LanguageCode {
            require(REGEX.matches(code)) { "Invalid language code: $code" }
            return LanguageCode(code)
        }
    }
    override fun toString(): String = value
}