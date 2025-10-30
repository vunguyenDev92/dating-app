package com.example.datingapp.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SendOTPRequest(
    val phone: String,
    val email: String,
)

@Serializable
data class VerifyOTPRequest(
    val phone: String,
    val email: String,
    val code: String,
    @SerialName("first_name")
    val firstName: String,
    @SerialName("last_name")
    val lastName: String,
)

@Serializable
data class RefreshTokenRequest(
    @SerialName("refresh_token")
    val refreshToken: String,
)
