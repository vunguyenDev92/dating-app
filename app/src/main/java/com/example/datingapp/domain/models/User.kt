package com.example.datingapp.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val phone: String,
    val email: String,
    @SerialName("first_name")
    val firstName: String,
    @SerialName("last_name")
    val lastName: String,
    val verified: Boolean,
    @SerialName("created_at")
    val createdAt: String? = null,
    val bio: String? = null,
    val city: String? = null,
    val age: Int? = null,
    @SerialName("profile_photo")
    val profilePhoto: String? = null,
)
