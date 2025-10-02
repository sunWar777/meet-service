package com.luxury.interfaces.rest.mapper

import com.luxury.app.command.CreateUser
import com.luxury.domain.model.User
import com.luxury.domain.model.UserRole
import com.luxury.interfaces.rest.dto.request.UserCreateRequest
import com.luxury.interfaces.rest.dto.UserDto

fun UserCreateRequest.toParams(): CreateUser.Params =
    CreateUser.Params(
        email = email,
        passwordHash = passwordHash,
        role = role?.let { UserRole.valueOf(it.uppercase()) } ?: UserRole.ORGANIZER,
        isVerified = isVerified ?: false
    )

fun User.toDto() = UserDto(
    id = id,
    email = email,
    role = role.name,
    isVerified = isVerified,
    createdAt = createdAt,
    lastLogin = lastLogin
)
