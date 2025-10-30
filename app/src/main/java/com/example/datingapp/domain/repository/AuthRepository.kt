package com.example.datingapp.domain.repository

import com.example.datingapp.domain.models.AuthResult
import com.example.datingapp.domain.models.LogoutResponse
import com.example.datingapp.domain.models.SendOTPResponse
import com.example.datingapp.domain.models.User
import com.example.datingapp.domain.models.VerifyOTPResponse

interface AuthRepository {
    suspend fun sendOTP(
        phone: String,
        email: String,
    ): AuthResult<SendOTPResponse>

    suspend fun verifyOTP(
        phone: String,
        email: String,
        code: String,
        firstName: String,
        lastName: String,
    ): AuthResult<VerifyOTPResponse>

    suspend fun refreshToken(): AuthResult<RefreshTokenResponse>

    suspend fun logout(): AuthResult<LogoutResponse>

    suspend fun isAuthenticated(): Boolean

    suspend fun getUser(): AuthResult<User>
}
