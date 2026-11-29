package com.example.jetx.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String = "",
    val email: String = "",
    @SerialName("first_name") val firstName: String = "",
    @SerialName("last_name") val lastName: String = "",
    @SerialName("phone_number") val phoneNumber: String = "",
    val country: String = "",
    val city: String = "",
    val address: String = "",
    @SerialName("passport_number") val passportNumber: String = "",
    val role: String = "CLIENT"
)