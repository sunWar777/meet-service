package com.luxury.common.error

import jakarta.enterprise.context.ApplicationScoped
import jakarta.validation.ConstraintViolationException
import jakarta.ws.rs.WebApplicationException
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import jakarta.ws.rs.ext.ExceptionMapper
import org.hibernate.exception.ConstraintViolationException as HibernateConstraintViolationException
import java.util.*

@ApplicationScoped
class GlobalExceptionMapper : ExceptionMapper<Throwable> {

    override fun toResponse(t: Throwable): Response {
        val id = UUID.randomUUID().toString()

        return when (t) {
            is WebApplicationException -> {
                // то, что специально кинули сами (400/404/409/401 и т.д.)
                val status = t.response?.status ?: 500
                val err = ApiError(
                    id = id,
                    status = status,
                    code = statusToCode(status),
                    message = t.message ?: statusText(status)
                )
                build(err, status)
            }

            is ConstraintViolationException -> {
                // Bean Validation (@NotNull, @Email и т.д.)
                val errors = t.constraintViolations.map {
                    FieldError(field = it.propertyPath.toString(), error = it.message)
                }
                val status = 400
                val err = ApiError(
                    id = id, status = status,
                    code = "VALIDATION_ERROR",
                    message = "Validation failed",
                    errors = errors
                )
                build(err, status)
            }

            is HibernateConstraintViolationException -> {
                // Нарушение ограничений БД (FK/Unique и т.д.)
                val (status, code, message) = when {
                    // 23505 — unique_violation
                    t.sqlException?.sqlState == "23505" -> Triple(409, "UNIQUE_VIOLATION", "Unique constraint violated")
                    // 23503 — foreign_key_violation
                    t.sqlException?.sqlState == "23503" -> Triple(
                        409,
                        "FK_VIOLATION",
                        "Foreign key constraint violated"
                    )

                    else -> Triple(409, "CONSTRAINT_VIOLATION", "Constraint violation")
                }
                val err = ApiError(
                    id = id, status = status, code = code, message = message
                )
                build(err, status)
            }

            is IllegalArgumentException -> {
                // Неправильные значения (например, неверный enum)
                val status = 400
                val err = ApiError(
                    id = id, status = status,
                    code = "BAD_REQUEST",
                    message = t.message ?: "Invalid request"
                )
                build(err, status)
            }

            else -> {
                // Неожиданное (не светим стектрейс клиенту)
                val status = 500
                val err = ApiError(
                    id = id, status = status,
                    code = "INTERNAL_ERROR",
                    message = "Internal server error"
                )
                build(err, status)
            }
        }
    }

    private fun build(err: ApiError, status: Int): Response =
        Response.status(status)
            .type(MediaType.APPLICATION_JSON_TYPE)
            .entity(err)
            .build()

    private fun statusToCode(status: Int) = when (status) {
        400 -> "BAD_REQUEST"
        401 -> "UNAUTHORIZED"
        403 -> "FORBIDDEN"
        404 -> "NOT_FOUND"
        409 -> "CONFLICT"
        else -> "HTTP_$status"
    }

    private fun statusText(status: Int) = when (status) {
        400 -> "Bad request"
        401 -> "Unauthorized"
        403 -> "Forbidden"
        404 -> "Not found"
        409 -> "Conflict"
        else -> "HTTP $status"
    }
}
