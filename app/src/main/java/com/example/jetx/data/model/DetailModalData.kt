package com.example.jetx.data.model

import androidx.annotation.DrawableRes

/**
 * Modelo de datos unificado para alimentar el modal de detalle emergente
 * independientemente de si proviene de Destinos, Eventos o Servicios.
 */
data class DetailModalData(
    val categoryTitle: String,        // "Destinos", "Eventos", "Servicios"
    val title: String,                // Ej. "Londres, Reino Unido"
    val subtitle: String,             // Ej. "EGLF • Farnborough Executive FBO"
    val description: String,          // Descripción ejecutiva completa
    val specifications: List<Pair<String, String>> = emptyList(), // Clave -> Valor (ej. "Tiempo estimado" -> "8h 15m")
    val actionButtonText: String = "Solicitar cotización",
    @DrawableRes val imageResId: Int? = null
)