package com.example.jetx.presentation.components.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.presentation.screen.booking.FlightRoute
import com.example.jetx.presentation.components.JetXButton
import com.example.jetx.presentation.components.JetXButtonVariant

@Composable
fun FlightHudCard(
    flight: FlightRoute,
    onDismiss: () -> Unit,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF141923).copy(alpha = 0.95f))
            .border(
                1.dp,
                if (flight.isEmptyLeg) Color(0xFFF59E0B) else Color.White.copy(alpha = 0.15f),
                RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (flight.isEmptyLeg) "EMPTY LEG VIP" else "VUELO EN CURSO",
                    color = if (flight.isEmptyLeg) Color(0xFFFBBF24) else Color.Gray,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "✕",
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.clickable { onDismiss() }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${flight.origin.icaoCode} ➔ ${flight.dest.icaoCode}",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${flight.origin.city} a ${flight.dest.city}",
                color = Color.LightGray,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            JetXButton(
                text = if (flight.isEmptyLeg) "Reservar con 65% OFF" else "Ver detalles del vuelo",
                onClick = onActionClick,
                modifier = Modifier.fillMaxWidth(),
                variant = if (flight.isEmptyLeg) JetXButtonVariant.PRIMARY else JetXButtonVariant.SECONDARY
            )
        }
    }
}