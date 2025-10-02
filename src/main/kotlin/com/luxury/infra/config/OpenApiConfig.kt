package com.luxury.infra.config

import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType
import org.eclipse.microprofile.openapi.annotations.info.Contact
import org.eclipse.microprofile.openapi.annotations.info.Info
import org.eclipse.microprofile.openapi.annotations.info.License
import org.eclipse.microprofile.openapi.annotations.tags.Tag
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme

@OpenAPIDefinition(
    info = Info(
        title = "Luxury Events API",
        version = "1.0",
        description = "Read/Write API для событий и организаторов",
        contact = Contact(name = "Events Team", email = "support@events.local"),
        license = License(name = "Proprietary")
    ),
    tags = [
        Tag(name = "Events: Commands", description = "Создание/изменение/публикация событий"),
        Tag(name = "Events: Query", description = "Публичное чтение событий"),
        Tag(name = "Organizers: Commands", description = "Управление профилями организаторов"),
        Tag(name = "Organizers: Query", description = "Чтение профилей организаторов")
    ]
)
@SecurityScheme(
    securitySchemeName = "bearer",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
class OpenApiConfig