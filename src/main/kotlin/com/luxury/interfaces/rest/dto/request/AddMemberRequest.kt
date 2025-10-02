package com.luxury.interfaces.rest.dto.request

import java.util.*

data class AddMemberRequest(
    val userId: UUID,
    val role: String  // ADMIN | VIEWER
)