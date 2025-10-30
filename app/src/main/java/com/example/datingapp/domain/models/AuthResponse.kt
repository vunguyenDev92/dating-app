package com.example.datingapp.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SendOTPResponse(
    val success: Boolean,
    val message: String,
    val phone: String,
    val email: String,
    @SerialName("expires_in")
    val expiresIn: Int,
)

@Serializable
data class VerifyOTPResponse(
    val success: Boolean,
    val message: String,
    val user: User? = null,
    val tokens: AuthTokens? = null,
)

@Serializable
data class LogoutResponse(
    val success: Boolean,
    val message: String,
)

@Serializable
data class RefreshTokenResponse(
    val success: Boolean,
    @SerialName("access_token")
    val accessToken: String,
    @SerialName("expires_in")
    val expiresIn: Int = 3600,
)
