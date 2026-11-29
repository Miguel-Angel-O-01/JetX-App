package com.example.jetx.presentation.screen.record

import androidx.compose.ui.graphics.vector.ImageVector

enum class RecordFilter(val label: String) {
    TODAS("Todas"),
    CHARTER("Vuelos privados"),
    EMPTY_LEGS("Empty Legs")
}

data class FlightRecordItem(
    val id: String,
    val bookingReference: String,       // Ej: "#JX-9824"
    val originIcao: String,             // Ej: "KMIA"
    val originCity: String,             // Ej: "Miami, EE. UU."
    val destinationIcao: String,        // Ej: "KTEB"
    val destinationCity: String,        // Ej: "Nueva York, EE. UU."
    val formattedDate: String,          // Ej: "28 Sep" (para agrupar)
    val formattedTime: String,          // Ej: "12:14 AM"
    val totalAmountUsd: Double,         // Ej: 14500.00
    val isArrival: Boolean = false,     // false: Salida (FlightTakeoff), true: Llegada (FlightLand)
    val isEmptyLeg: Boolean = false,    // true si fue tarifa con descuento
    val statusText: String = "Completado"
)

data class RecordUiState(
    val selectedFilter: RecordFilter = RecordFilter.TODAS,
    // Lista vacía por defecto para que inicie limpia y se llene con reservas reales
    val flights: List<FlightRecordItem> = emptyList(),
    val isLoading: Boolean = false
)