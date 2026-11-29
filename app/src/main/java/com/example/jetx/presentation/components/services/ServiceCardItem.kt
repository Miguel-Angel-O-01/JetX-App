package com.example.jetx.presentation.components.services

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.presentation.screen.services.ServiceItemModel

@Composable
fun ServiceCardItem(
    item: ServiceItemModel,
    onToggleSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            // Mismo azul carbón medianoche de las tarjetas "Para ti" de BookingScreen
            .background(Color(0xFF0F1522))
            .border(
                1.dp,
                if (item.isSelected) Color.White.copy(alpha = 0.35f) else Color.White.copy(alpha = 0.07f),
                RoundedCornerShape(22.dp)
            )
            .clickable { onToggleSelect() }
            .padding(18.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // Fila Superior: Badge de Categoría/Protocolo y Selector VIP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Badge técnico en cian sutil (mismo estilo que EGLF • 8h 15m)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFF38BDF8).copy(alpha = 0.12f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = item.category.label.uppercase(),
                            color = Color(0xFF38BDF8),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "ON-DEMAND VIP",
                        color = Color.White.copy(alpha = 0.35f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Checkbox / Botón de Estado circular exclusivo
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(if (item.isSelected) Color.White else Color(0xFF161E2D))
                        .border(
                            1.dp,
                            if (item.isSelected) Color.White else Color.White.copy(alpha = 0.15f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (item.isSelected) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Seleccionado",
                            tint = Color.Black,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        // Símbolo discreto de avión despegando o más
                        Text(
                            text = "+",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Light
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Título Principal
            Text(
                text = item.title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.2.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Descripción con tono plateado suave
            Text(
                text = item.description,
                color = Color.White.copy(alpha = 0.50f),
                fontSize = 12.sp,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Fila Inferior: Precio en formato corporativo JetX
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${String.format("%,.0f", item.priceUsd)}",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "USD / TRAYECTO",
                        color = Color.White.copy(alpha = 0.40f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }

                if (item.isSelected) {
                    Text(
                        text = "AÑADIDO AL VUELO",
                        color = Color(0xFF38BDF8),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF050505)
@Composable
fun ServiceCardItemPreview() {
    val sampleItem = ServiceItemModel(
        id = "srv_1",
        title = "Chauffeur Maybach Pista",
        description = "Traslado privado desde su residencia directo a la rampa del jet.",
        priceUsd = 850.0,
        category = com.example.jetx.presentation.screen.services.ServiceCategoryType.TRANSFERS,
        isSelected = true
    )
    Box(modifier = Modifier.padding(16.dp)) {
        ServiceCardItem(item = sampleItem, onToggleSelect = {})
    }
}