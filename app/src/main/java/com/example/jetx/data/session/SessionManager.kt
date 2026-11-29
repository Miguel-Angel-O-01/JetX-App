package com.example.jetx.data.session

import com.example.jetx.data.remote.SupabaseClientProvider
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object SessionManager {
    private val _isGuestMode = MutableStateFlow(false)
    val isGuestMode = _isGuestMode.asStateFlow()

    fun enterGuestMode() {
        _isGuestMode.value = true
    }

    fun exitGuestMode() {
        _isGuestMode.value = false
    }

    fun hasAuthenticatedSession(): Boolean {
        return SupabaseClientProvider.client.auth.currentSessionOrNull() != null
    }
}