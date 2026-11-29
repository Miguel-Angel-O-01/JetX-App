package com.example.jetx.presentation.screen.ordersummary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.jetx.data.model.FlightRequestInsertDto
import com.example.jetx.data.remote.SupabaseClientProvider
import com.example.jetx.presentation.components.booking.FlightModality
import com.example.jetx.presentation.components.booking.JetTierOption
import com.example.jetx.presentation.screen.booking.Airport
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.functions.functions
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.time.Instant
import java.util.Locale
import java.util.UUID
import kotlin.math.*

class OrderSummaryViewModel(
    origin: Airport,
    destination: Airport,
    selectedTier: JetTierOption,
    modality: FlightModality = FlightModality.CHARTER
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        buildInitialState(origin, destination, selectedTier, modality)
    )
    val uiState: StateFlow<OrderSummaryUiState> = _uiState.asStateFlow()

    init {
        val currentUserEmail = runCatching {
            SupabaseClientProvider.client.auth.currentUserOrNull()?.email.orEmpty()
        }.getOrDefault("")
        if (currentUserEmail.isNotBlank()) {
            _uiState.update { it.copy(passengerEmail = currentUserEmail) }
        }
    }

    fun incrementPassengers() {
        _uiState.update { current ->
            if (current.passengers >= 16 || current.isSubmitting) current
            else recalculateTotals(current.copy(passengers = current.passengers + 1))
        }
    }

    fun decrementPassengers() {
        _uiState.update { current ->
            if (current.passengers <= 1 || current.isSubmitting) current
            else recalculateTotals(current.copy(passengers = current.passengers - 1))
        }
    }

    fun confirmOrder() {
        val snapshot = _uiState.value
        if (snapshot.isSubmitting) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSubmitting = true,
                    paymentStepText = "Autorizando pago privado...",
                    errorMessage = null
                )
            }
            try {
                delay(800)
                _uiState.update {
                    it.copy(paymentStepText = "Registrando venta en Supabase...")
                }

                val currentUserId = SupabaseClientProvider.client.auth.currentUserOrNull()?.id
                    ?: throw IllegalStateException("Debes iniciar sesión para confirmar la reserva.")

                val payload = FlightRequestInsertDto(
                    usuarioId = currentUserId,
                    origenCodigo = snapshot.origin.icaoCode,
                    destinoCodigo = snapshot.destination.icaoCode,
                    fechaSolicitada = Instant.now().toString(),
                    pasajeros = snapshot.passengers,
                    estado = "Confirmado",
                    montoTotalUsd = snapshot.totalPriceUsd,
                    aeronaveModelo = snapshot.selectedTier.tierName
                )

                SupabaseClientProvider.client
                    .from("flight_requests")
                    .insert(payload)

                _uiState.update {
                    it.copy(paymentStepText = "Emitiendo boleto aéreo VIP...")
                }

                val bookingRef = "JTX-${UUID.randomUUID().toString().take(6).uppercase()}"
                val currentUserEmail = SupabaseClientProvider.client.auth.currentUserOrNull()?.email
                val recipientEmail = snapshot.passengerEmail.ifBlank { currentUserEmail.orEmpty().ifBlank { "miguelw2116@outlook.com" } }
                val formattedTotal = String.format(Locale.US, "%,.2f", snapshot.totalPriceUsd)

                runCatching {
                    SupabaseClientProvider.client.functions.invoke(
                        function = "send-flight-ticket",
                        body = buildJsonObject {
                            put("passengerEmail", recipientEmail)
                            put("bookingRef", bookingRef)
                            put("originIcao", snapshot.origin.icaoCode)
                            put("destinationIcao", snapshot.destination.icaoCode)
                            put("aircraftModel", snapshot.selectedTier.tierName)
                            put("passengers", snapshot.passengers)
                            put("totalPriceUsd", formattedTotal)
                        }
                    )
                }.onFailure { err ->
                    err.printStackTrace()
                }

                delay(500)

                _uiState.update {
                    it.copy(
                        isSubmitting = false,
                        paymentStepText = "",
                        ticketIssued = true,
                        confirmedBookingRef = bookingRef
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isSubmitting = false,
                        paymentStepText = "",
                        errorMessage = e.message ?: "No se pudo procesar la reserva"
                    )
                }
            }
        }
    }

    fun dismissTicket() {
        _uiState.update { it.copy(ticketIssued = false) }
    }

    private fun buildInitialState(
        origin: Airport,
        destination: Airport,
        selectedTier: JetTierOption,
        modality: FlightModality
    ): OrderSummaryUiState {
        val distanceNm = calculateDistanceNm(origin.lat, origin.lon, destination.lat, destination.lon)
        val cruiseSpeedKnots = when (selectedTier.id) {
            "tier_premiere" -> 450.0
            "tier_gold" -> 485.0
            "tier_platinum" -> 510.0
            "tier_black" -> 525.0
            else -> 470.0
        }
        val rawHours = (distanceNm / cruiseSpeedKnots).coerceIn(0.8, 16.5)
        val wholeHours = rawHours.toInt()
        val minutes = ((rawHours - wholeHours) * 60).roundToInt().let { if (it == 60) 0 else it }
        val adjustedHours = if (minutes == 0 && rawHours > 0.8) wholeHours + 1 else wholeHours
        val flightTimeText = "${adjustedHours}h ${minutes.toString().padStart(2, '0')}m"

        val fboFeeUsd = 1850.0
        val initial = OrderSummaryUiState(
            origin = origin,
            destination = destination,
            selectedTier = selectedTier,
            modality = modality,
            passengers = 4,
            distanceNm = distanceNm,
            estimatedFlightTimeText = flightTimeText,
            fboFeeUsd = fboFeeUsd
        )
        return recalculateTotals(initial)
    }

    private fun recalculateTotals(state: OrderSummaryUiState): OrderSummaryUiState {
        val tierBase = when (state.selectedTier.id) {
            "tier_premiere" -> 95000.0
            "tier_gold" -> 145000.0
            "tier_platinum" -> 260000.0
            "tier_black" -> 395000.0
            else -> 110000.0
        }.let { base ->
            if (state.modality == FlightModality.EMPTY_LEG) base * 0.45 else base
        }

        val extraPassengerFee = (state.passengers - 4).coerceAtLeast(0) * 1200.0
        val basePriceUsd = tierBase + extraPassengerFee
        val totalPriceUsd = basePriceUsd + state.fboFeeUsd

        return state.copy(
            basePriceUsd = basePriceUsd,
            totalPriceUsd = totalPriceUsd
        )
    }

    private fun calculateDistanceNm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val earthRadiusNm = 3440.065
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val rLat1 = Math.toRadians(lat1)
        val rLat2 = Math.toRadians(lat2)

        val a = sin(dLat / 2).pow(2) + cos(rLat1) * cos(rLat2) * sin(dLon / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return earthRadiusNm * c
    }
}

class OrderSummaryViewModelFactory(
    private val origin: Airport,
    private val destination: Airport,
    private val selectedTier: JetTierOption,
    private val modality: FlightModality
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OrderSummaryViewModel::class.java)) {
            return OrderSummaryViewModel(origin, destination, selectedTier, modality) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}