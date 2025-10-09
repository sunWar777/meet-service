package com.luxury.event.domain.value

data class Address(
    val country: String,
    val city: String,
    val street: String,
    val lat: Double?,
    val lon: Double?
)