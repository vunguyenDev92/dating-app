package com.example.datingapp.domain.usecase.auth

import android.util.Log
import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.LogoutResponse
import com.example.datingapp.domain.repository.AuthRepository

class LogoutUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): AuthResult<LogoutResponse> =
        try {
            Log.d("LogoutUseCase", "Starting logout")
            authRepository.logout()
        } catch (e: Exception) {
            Log.e("LogoutUseCase", "Error: ${e.message}", e)
            AuthResult.Failure(e)
        }
}
