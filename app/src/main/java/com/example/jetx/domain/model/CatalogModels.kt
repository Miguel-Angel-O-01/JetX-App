package com.example.jetx.domain.model

import androidx.annotation.DrawableRes

data class DestinationItem(
    val id: String,
    val city: String,
    val country: String,
    val icaoCode: String,
    val estimatedFlightHours: String,
    val recommendedJet: String,
    @DrawableRes val imageResId: Int? = null
)

data class EventItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val location: String,
    val tag: String,
    @DrawableRes val imageResId: Int? = null
)

data class ServiceOptionItem(
    val id: String,
    val title: String,
    val description: String,
    val tag: String,
    @DrawableRes val imageResId: Int? = null
)