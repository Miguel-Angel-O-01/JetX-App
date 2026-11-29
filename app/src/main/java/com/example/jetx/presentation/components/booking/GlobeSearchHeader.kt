package com.example.jetx.presentation.components.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.presentation.components.JetXHeader
import com.example.jetx.presentation.components.JetXMap
import com.example.jetx.presentation.screen.booking.BookingUiState

@Composable
fun GlobeSearchHeader(
    uiState: BookingUiState,
    globeHeight: Dp,
    originInput: String = "",
    destinationInput: String = "",
    onOpenPlanningSheet: () -> Unit,
    onFlightTapped: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val headerLabel = when {
        originInput.isBlank() && destinationInput.isBlank() -> "¿Hacia dónde vas?"
        originInput.isNotBlank() && destinationInput.isBlank() -> "$originInput ➔ Destino"
        originInput.isBlank() && destinationInput.isNotBlank() -> "Origen ➔ $destinationInput"
        else -> "$originInput ➔ $destinationInput"
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(globeHeight)
    ) {
        JetXMap(
            originLat = uiState.originLat,
            originLon = uiState.originLon,
            destLat = uiState.destLat,
            destLon = uiState.destLon,
            currentLat = uiState.currentLat,
            currentLon = uiState.currentLon,
            currentBearing = uiState.currentBearing,
            currentAltitudeMetres = uiState.currentAltitudeMetres,
            outsideTempCelsius = uiState.outsideTempCelsius,
            backgroundFlights = uiState.backgroundFlights,
            onFlightTapped = onFlightTapped,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            JetXHeader()

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF303030).copy(alpha = 0.80f))
                    .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(50))
                    .clickable { onOpenPlanningSheet() }
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Icon(
                        imageVector = Icons.Default.FlightTakeoff,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )

                    Text(
                        text = headerLabel,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 10.dp)
                    )

                    Text(
                        text = "Buscar",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}