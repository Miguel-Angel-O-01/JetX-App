package com.example.jetx.presentation.screen.account

enum class ProfileType(val label: String, val badge: String) {
    BUSINESS("Business", "Cuenta Corporativa"),
    PERSONAL("Personal", "Cuenta Individual")
}

data class AccountUiState(
    val fullName: String = "Miguel Olmedo",
    val email: String = "miguelw2116@outlook.com",
    val membershipTier: String = "Jet X Black Card",
    val ratingText: String = "5.0 ★ VIP",
    val activeProfile: ProfileType = ProfileType.BUSINESS,
    val passportRegistered: Boolean = true,
    val delegateCount: Int = 1,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)