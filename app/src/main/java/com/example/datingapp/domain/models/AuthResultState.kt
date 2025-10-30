package com.example.datingapp.domain.models

sealed class AuthResult<out T> {
    data class Success<T>(
        val data: T,
    ) : AuthResult<T>()

    data class Failure(
        val exception: Exception,
    ) : AuthResult<Nothing>()

    data object Loading : AuthResult<Nothing>()
}

sealed class AuthState {
    data object Unauthenticated : AuthState()

    data object Authenticating : AuthState()

    data class Authenticated(
        val user: User,
    ) : AuthState()

    data class Error(
        val message: String,
    ) : AuthState()
}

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
