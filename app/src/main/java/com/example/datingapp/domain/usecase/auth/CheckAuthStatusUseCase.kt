package com.example.datingapp.domain.usecase.auth

import android.util.Log
import com.example.datingapp.domain.repository.AuthRepository

class CheckAuthStatusUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): Boolean =
        try {
            Log.d("CheckAuthStatusUseCase", "Checking auth status")
            authRepository.isAuthenticated()
        } catch (e: Exception) {
            Log.e("CheckAuthStatusUseCase", "Error: ${e.message}", e)
            false
        }
}
