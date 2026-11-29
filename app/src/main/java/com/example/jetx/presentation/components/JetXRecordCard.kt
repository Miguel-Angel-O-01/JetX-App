package com.example.jetx.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightLand
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.presentation.screen.record.FlightRecordItem

@Composable
fun JetXRecordCard(
    item: FlightRecordItem,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF141923).copy(alpha = 0.90f))
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono contextual: FlightLand para llegada, FlightTakeoff para salida
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF1E2430))
                    .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (item.isArrival) Icons.Default.FlightLand else Icons.Default.FlightTakeoff,
                    contentDescription = null,
                    tint = if (item.isEmptyLeg) Color(0xFFF59E0B) else Color(0xFF38BDF8),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Información de ruta y hora
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${item.originIcao} ➔ ${item.destinationIcao}",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${item.originCity} a ${item.destinationCity}",
                    color = Color.White.copy(alpha = 0.60f),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.formattedTime,
                    color = Color.White.copy(alpha = 0.40f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tarifa en USD estilo Uber
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${String.format("%,.2f", item.totalAmountUsd)} US$",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                if (item.isEmptyLeg) {
                    Text(
                        text = "EMPTY LEG",
                        color = Color(0xFFF59E0B),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF050505)
@Composable
fun JetXRecordCardPreview() {
    val sampleItem = FlightRecordItem(
        id = "rec_1",
        bookingReference = "#JX-9824",
        originIcao = "KMIA",
        originCity = "Miami, EE. UU.",
        destinationIcao = "KTEB",
        destinationCity = "Nueva York, EE. UU.",
        formattedDate = "28 Sep",
        formattedTime = "12:14 AM",
        totalAmountUsd = 14500.0,
        isArrival = false,
        isEmptyLeg = true
    )
    Box(modifier = Modifier.padding(16.dp)) {
        JetXRecordCard(item = sampleItem)
    }
}