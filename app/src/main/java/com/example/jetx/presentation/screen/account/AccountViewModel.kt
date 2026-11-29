package com.example.jetx.presentation.screen.account

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AccountViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AccountUiState())
    val uiState: StateFlow<AccountUiState> = _uiState.asStateFlow()

    fun switchProfile(profile: ProfileType) {
        _uiState.update { it.copy(activeProfile = profile) }
    }

    fun logout(onLoggedOut: () -> Unit) {
        // En su momento se llamará al caso de uso de autenticación
        onLoggedOut()
    }
}