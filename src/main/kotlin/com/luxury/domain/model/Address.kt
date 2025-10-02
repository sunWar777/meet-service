package com.luxury.domain.model

data class Address(
    val countryCode: String,      // ISO-3166-1 alpha-2
    val cityCode: String,         // твой код города
    val venueName: String? = null,
    val addressLine: String? = null,
    val lat: Double? = null,
    val lng: Double? = null,
)