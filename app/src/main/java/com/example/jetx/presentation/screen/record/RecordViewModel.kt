package com.example.jetx.presentation.screen.record

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RecordViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RecordUiState())
    val uiState: StateFlow<RecordUiState> = _uiState.asStateFlow()

    fun onFilterSelected(filter: RecordFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }

    /**
     * Esta función se invocará automáticamente al finalizar con éxito
     * el ciclo de reserva (Checkout / Confirmación de vuelo) o al leer
     * los vuelos del usuario desde la base de datos.
     */
    fun registerNewBooking(record: FlightRecordItem) {
        _uiState.update { current ->
            current.copy(flights = listOf(record) + current.flights)
        }
    }
}