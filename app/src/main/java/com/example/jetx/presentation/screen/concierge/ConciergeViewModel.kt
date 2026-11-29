package com.example.jetx.presentation.screen.concierge

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class ConciergeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ConciergeUiState())
    val uiState: StateFlow<ConciergeUiState> = _uiState.asStateFlow()

    fun toggleOverlay(visible: Boolean) {
        _uiState.update { it.copy(isOverlayVisible = visible) }
    }

    fun toggleHistoryDrawer(open: Boolean) {
        _uiState.update { it.copy(isHistoryDrawerOpen = open) }
    }

    fun toggleAttachmentMenu(open: Boolean) {
        _uiState.update { it.copy(isAttachmentMenuOpen = open) }
    }

    fun onInputChanged(text: String) {
        _uiState.update { it.copy(currentInput = text) }
    }

    fun sendMessage() {
        val text = _uiState.value.currentInput.trim()
        if (text.isBlank()) return

        val now = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val userMsg = ChatMessage(UUID.randomUUID().toString(), text, isFromUser = true, now)

        _uiState.update {
            it.copy(
                messages = it.messages + userMsg,
                currentInput = "",
                isThinking = true
            )
        }

        // AQUÍ CONECTAREMOS GEMINI SDK / CALLING
        // Por ahora simulamos la recepción de un eco o confirmación ejecutiva
    }

    fun deleteSession(sessionId: String) {
        _uiState.update { current ->
            current.copy(historySessions = current.historySessions.filter { it.id != sessionId })
        }
    }

    fun clearAllHistory() {
        _uiState.update { it.copy(historySessions = emptyList()) }
    }
}