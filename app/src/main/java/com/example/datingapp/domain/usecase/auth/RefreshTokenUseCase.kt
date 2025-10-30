package com.example.datingapp.domain.usecase.auth

import android.util.Log
import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.RefreshTokenResponse
import com.example.datingapp.domain.repository.AuthRepository

class RefreshTokenUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): AuthResult<RefreshTokenResponse> =
        try {
            Log.d("RefreshTokenUseCase", "Refreshing token")
            authRepository.refreshToken()
        } catch (e: Exception) {
            Log.e("RefreshTokenUseCase", "Error: ${e.message}", e)
            AuthResult.Failure(e)
        }
}
