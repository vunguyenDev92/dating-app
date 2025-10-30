package com.example.datingapp.domain.usecase.auth

import android.util.Log
import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.VerifyOTPResponse
import com.example.datingapp.domain.repository.AuthRepository
import com.example.datingapp.validation.ValidationHelper

class VerifyOTPUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(
        phone: String,
        email: String,
        code: String,
        firstName: String,
        lastName: String,
    ): AuthResult<VerifyOTPResponse> {
        return try {
            Log.d("VerifyOTPUseCase", "Starting OTP verification")

            // Trim inputs
            val trimmedPhone = phone.trim()
            val trimmedEmail = email.trim()
            val trimmedCode = code.trim()
            val trimmedFirstName = firstName.trim()
            val trimmedLastName = lastName.trim()

            // Validate phone
            if (!ValidationHelper.isValidPhone(trimmedPhone)) {
                return AuthResult.Failure(Exception("Invalid phone format"))
            }

            // Validate email
            if (!ValidationHelper.isValidEmail(trimmedEmail)) {
                return AuthResult.Failure(Exception("Invalid email format"))
            }

            // Validate OTP
            if (!ValidationHelper.isValidOTP(trimmedCode)) {
                return AuthResult.Failure(Exception("OTP must be 6 digits"))
            }

            // Validate first name
            if (trimmedFirstName.isEmpty()) {
                return AuthResult.Failure(Exception("First name is required"))
            }
            if (!ValidationHelper.isValidName(trimmedFirstName)) {
                return AuthResult.Failure(
                    Exception("First name must be 2-50 characters (letters, spaces, hyphens only)"),
                )
            }

            // Validate last name
            if (trimmedLastName.isEmpty()) {
                return AuthResult.Failure(Exception("Last name is required"))
            }
            if (!ValidationHelper.isValidName(trimmedLastName)) {
                return AuthResult.Failure(
                    Exception("Last name must be 2-50 characters (letters, spaces, hyphens only)"),
                )
            }

            Log.d("VerifyOTPUseCase", "All validations passed. Verifying with repository...")

            // Call repository
            authRepository.verifyOTP(
                trimmedPhone,
                trimmedEmail,
                trimmedCode,
                trimmedFirstName,
                trimmedLastName,
            )
        } catch (e: Exception) {
            Log.e("VerifyOTPUseCase", "Error: ${e.message}", e)
            AuthResult.Failure(e)
        }
    }
}
