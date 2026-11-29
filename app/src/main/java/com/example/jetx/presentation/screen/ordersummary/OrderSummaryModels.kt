package com.example.jetx.presentation.screen.ordersummary

import com.example.jetx.presentation.screen.booking.Airport
import com.example.jetx.presentation.components.booking.FlightModality
import com.example.jetx.presentation.components.booking.JetTierOption

data class OrderSummaryUiState(
    val origin: Airport,
    val destination: Airport,
    val selectedTier: JetTierOption,
    val modality: FlightModality = FlightModality.CHARTER,
    val passengers: Int = 4,
    val distanceNm: Double = 0.0,
    val estimatedFlightTimeText: String = "0h 00m",
    val basePriceUsd: Double = 0.0,
    val fboFeeUsd: Double = 1850.0,
    val totalPriceUsd: Double = 0.0,
    val isSubmitting: Boolean = false,
    val paymentStepText: String = "",
    val ticketIssued: Boolean = false,
    val passengerEmail: String = "",
    val errorMessage: String? = null,
    val confirmedBookingRef: String? = null
)
