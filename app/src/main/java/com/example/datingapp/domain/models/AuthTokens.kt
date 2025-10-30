package com.example.datingapp.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthTokens(
    @SerialName("access_token")
    val accessToken: String,
    @SerialName("refresh_token")
    val refreshToken: String,
    @SerialName("token_type")
    val tokenType: String = "Bearer",
    @SerialName("expires_in")
    val expiresIn: Int = 3600,
) {
    fun isExpired(): Boolean {
        val expiryTimeMs = System.currentTimeMillis() + (expiresIn * 1000)
        return System.currentTimeMillis() >= expiryTimeMs
    }
}
