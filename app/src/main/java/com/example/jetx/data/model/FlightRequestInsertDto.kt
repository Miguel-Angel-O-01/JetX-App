package com.example.jetx.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlightRequestInsertDto(
    @SerialName("usuario_id") val usuarioId: String,
    @SerialName("origen_codigo") val origenCodigo: String,
    @SerialName("destino_codigo") val destinoCodigo: String,
    @SerialName("fecha_solicitada") val fechaSolicitada: String,
    @SerialName("pasajeros") val pasajeros: Int,
    @SerialName("estado") val estado: String = "Confirmado",
    @SerialName("monto_total_usd") val montoTotalUsd: Double,
    @SerialName("aeronave_modelo") val aeronaveModelo: String
)