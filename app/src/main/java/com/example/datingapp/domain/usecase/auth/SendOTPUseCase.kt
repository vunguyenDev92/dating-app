package com.example.datingapp.domain.usecase.auth

import android.util.Log
import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.SendOTPResponse
import com.example.datingapp.domain.repository.AuthRepository
import com.example.datingapp.validation.ValidationHelper

class SendOTPUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(
        phone: String,
        email: String,
    ): AuthResult<SendOTPResponse> {
        return try {
            Log.d("SendOTPUseCase", "Starting OTP send for: $phone, $email")

            // Trim inputs
            val trimmedPhone = phone.trim()
            val trimmedEmail = email.trim()

            // Validate phone
            if (trimmedPhone.isEmpty()) {
                return AuthResult.Failure(Exception("Phone number is required"))
            }
            if (!ValidationHelper.isValidPhone(trimmedPhone)) {
                return AuthResult.Failure(
                    Exception("Invalid phone format. Use +84 or 0 followed by 9-10 digits"),
                )
            }

            // Validate email
            if (trimmedEmail.isEmpty()) {
                return AuthResult.Failure(Exception("Email is required"))
            }
            if (!ValidationHelper.isValidEmail(trimmedEmail)) {
                return AuthResult.Failure(Exception("Invalid email format"))
            }

            Log.d("SendOTPUseCase", "Validation passed. Calling repository...")

            // Call repository
            authRepository.sendOTP(trimmedPhone, trimmedEmail)
        } catch (e: Exception) {
            Log.e("SendOTPUseCase", "Error: ${e.message}", e)
            AuthResult.Failure(e)
        }
    }
}
