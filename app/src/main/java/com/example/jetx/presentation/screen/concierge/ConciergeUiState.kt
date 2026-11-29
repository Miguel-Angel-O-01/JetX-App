package com.example.jetx.presentation.screen.concierge

data class ChatMessage(
    val id: String,
    val text: String,
    val isFromUser: Boolean,
    val timestamp: String
)

data class ChatSession(
    val id: String,
    val title: String, // Ej: "Consulta Catering Miami", "Itinerario KLAX a KJFK"
    val date: String
)

data class ConciergeUiState(
    val isOverlayVisible: Boolean = false,
    val isHistoryDrawerOpen: Boolean = false,
    val isAttachmentMenuOpen: Boolean = false,
    val currentInput: String = "",
    val isThinking: Boolean = false,
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            id = "welcome_msg",
            text = "Bienvenido a Jet X Concierge. Soy su asistente ejecutivo de vuelo. ¿En qué puedo asistirle hoy?",
            isFromUser = false,
            timestamp = "Ahora"
        )
    ),
    val historySessions: List<ChatSession> = listOf(
        ChatSession("s1", "Vuelo KLAX ➔ KJFK", "Ayer"),
        ChatSession("s2", "Catering VIP Mónaco F1", "24 Oct"),
        ChatSession("s3", "Consulta Gulfstream G600", "20 Oct")
    )
)