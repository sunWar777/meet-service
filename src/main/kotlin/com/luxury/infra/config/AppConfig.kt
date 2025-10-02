package com.luxury.infra.config

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces
import java.time.Clock

@ApplicationScoped
class AppConfig {
    @Produces
    fun clock(): Clock = Clock.systemUTC()
}