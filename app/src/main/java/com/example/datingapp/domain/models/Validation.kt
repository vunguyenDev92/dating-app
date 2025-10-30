package com.example.datingapp.domain.models

data class ValidationError(
    val field: String,
    val message: String,
)

sealed class ValidationResult {
    data object Valid : ValidationResult()

    data class Invalid(
        val errors: List<ValidationError>,
    ) : ValidationResult()
}
