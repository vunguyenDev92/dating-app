package com.example.datingapp.domain.usecase.user

import android.util.Log
import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.User
import com.example.datingapp.domain.repository.AuthRepository

class GetCurrentUserUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): AuthResult<User> =
        try {
            Log.d("GetCurrentUserUseCase", "Fetching current user")
            authRepository.getUser()
        } catch (e: Exception) {
            Log.e("GetCurrentUserUseCase", "Error: ${e.message}", e)
            AuthResult.Failure(e)
        }
}
