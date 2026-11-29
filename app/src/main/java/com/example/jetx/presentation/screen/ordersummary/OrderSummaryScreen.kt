package com.example.jetx.presentation.screen.ordersummary

import android.content.Intent
import androidx.annotation.DrawableRes
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.R
import com.example.jetx.presentation.theme.ArchivoBlack
import kotlin.math.roundToInt

@Composable
fun OrderSummaryScreen(
    uiState: OrderSummaryUiState,
    @DrawableRes cabinTopDownRes: Int? = null,
    @DrawableRes aircraftBannerRes: Int? = R.drawable.g600,
    onBack: () -> Unit,
    onIncrementPassengers: () -> Unit,
    onDecrementPassengers: () -> Unit,
    onConfirmOrder: () -> Unit,
    onFinishTicketFlow: () -> Unit = onBack,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current
    val bannerImage = aircraftBannerRes ?: cabinTopDownRes ?: R.drawable.g600

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 104.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF050505))
                    .padding(horizontal = 8.dp, vertical = 10.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Jet X",
                    fontFamily = ArchivoBlack,
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                Image(
                    painter = painterResource(id = bannerImage),
                    contentDescription = "Gulfstream G600",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF050505).copy(alpha = 0.15f),
                                    Color(0xFF050505).copy(alpha = 0.88f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "${uiState.selectedTier.tierName} • ${uiState.modality.label}",
                        color = Color(0xFF38BDF8),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Resumen de vuelo",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF0E131D),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.10f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("ORIGEN", color = Color.White.copy(alpha = 0.55f), fontSize = 11.sp)
                                Text(
                                    text = uiState.origin.city,
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${uiState.origin.icaoCode} • ${uiState.origin.name}",
                                    color = Color.White.copy(alpha = 0.65f),
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.FlightTakeoff,
                                contentDescription = null,
                                tint = Color(0xFF38BDF8),
                                modifier = Modifier
                                    .padding(horizontal = 10.dp)
                                    .size(22.dp)
                            )

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text("DESTINO", color = Color.White.copy(alpha = 0.55f), fontSize = 11.sp)
                                Text(
                                    text = uiState.destination.city,
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${uiState.destination.icaoCode} • ${uiState.destination.name}",
                                    color = Color.White.copy(alpha = 0.65f),
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 14.dp),
                            color = Color.White.copy(alpha = 0.10f)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SummaryMetricItem(
                                label = "Tiempo de vuelo",
                                value = uiState.estimatedFlightTimeText,
                                modifier = Modifier.weight(1f)
                            )
                            SummaryMetricItem(
                                label = "Distancia est.",
                                value = "${uiState.distanceNm.roundToInt()} NM",
                                modifier = Modifier.weight(1f)
                            )
                            SummaryMetricItem(
                                label = "Categoría",
                                value = uiState.selectedTier.tierName,
                                modifier = Modifier.weight(1.15f)
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF0E131D),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.10f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Pasajeros a bordo", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                            Text("Asistencia VIP y rampa privada", color = Color.White.copy(alpha = 0.60f), fontSize = 12.sp)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SmallRoundActionButton(symbol = "-", onClick = onDecrementPassengers)
                            Text(
                                text = uiState.passengers.toString(),
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            SmallRoundActionButton(symbol = "+", onClick = onIncrementPassengers)
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF0E131D),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.10f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Desglose de tarifa", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        PriceRow("Fletamento (${uiState.selectedTier.tierName})", formatUsd(uiState.basePriceUsd))
                        PriceRow("Manejo FBO y rampa", formatUsd(uiState.fboFeeUsd))
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 4.dp),
                            color = Color.White.copy(alpha = 0.12f)
                        )
                        PriceRow("Total estimado", formatUsd(uiState.totalPriceUsd), highlight = true)
                    }
                }

                uiState.errorMessage?.let { msg ->
                    Text(
                        text = msg,
                        color = Color(0xFFF87171),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // BOTÓN CÁPSULA FIJO ABAJO: "Confirmar orden"
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xFF050505).copy(alpha = 0.95f), Color(0xFF050505))
                    )
                )
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Button(
                onClick = onConfirmOrder,
                enabled = !uiState.isSubmitting,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF050505)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(
                    text = "Confirmar orden",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        // OVERLAY DE ANIMACIÓN DE PROCESAMIENTO DE PAGO
        if (uiState.isSubmitting) {
            PaymentProcessingOverlay(stepText = uiState.paymentStepText)
        }

        // BOLETO AÉREO EMITIDO TRAS EL PAGO
        if (uiState.ticketIssued && uiState.confirmedBookingRef != null) {
            FlightTicketDialog(
                uiState = uiState,
                bookingRef = uiState.confirmedBookingRef,
                onSendEmail = {
                    val body = buildString {
                        appendLine("Boleto Aéreo Jet X - Código: ${uiState.confirmedBookingRef}")
                        appendLine("Ruta: ${uiState.origin.city} (${uiState.origin.icaoCode}) -> ${uiState.destination.city} (${uiState.destination.icaoCode})")
                        appendLine("Categoría: ${uiState.selectedTier.tierName} (${uiState.modality.label})")
                        appendLine("Tiempo estimado: ${uiState.estimatedFlightTimeText}")
                        appendLine("Pasajeros: ${uiState.passengers}")
                        appendLine("Total: ${formatUsd(uiState.totalPriceUsd)}")
                    }
                    val emailIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "message/rfc822"
                        if (uiState.passengerEmail.isNotBlank()) {
                            putExtra(Intent.EXTRA_EMAIL, arrayOf(uiState.passengerEmail))
                        }
                        putExtra(Intent.EXTRA_SUBJECT, "Tu Boleto Aéreo Jet X • ${uiState.confirmedBookingRef}")
                        putExtra(Intent.EXTRA_TEXT, body)
                    }
                    context.startActivity(Intent.createChooser(emailIntent, "Enviar boleto por correo"))
                },
                onClose = onFinishTicketFlow
            )
        }
    }
}

@Composable
private fun PaymentProcessingOverlay(stepText: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "payment_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.86f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color(0xFF0E131D),
            border = BorderStroke(1.dp, Color(0xFF38BDF8).copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .scale(pulseScale)
                        .clip(CircleShape)
                        .background(Color(0xFF38BDF8).copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFF38BDF8),
                        strokeWidth = 3.dp,
                        modifier = Modifier.size(40.dp)
                    )
                }

                Text(
                    text = "Procesando pago",
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = stepText.ifBlank { "Confirmando operación..." },
                    color = Color.White.copy(alpha = 0.72f),
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun FlightTicketDialog(
    uiState: OrderSummaryUiState,
    bookingRef: String,
    onSendEmail: () -> Unit,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.88f))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color(0xFF0E131D),
            border = BorderStroke(1.dp, Color(0xFF38BDF8).copy(alpha = 0.40f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF34D399),
                        modifier = Modifier.size(26.dp)
                    )
                    Column {
                        Text(
                            text = "Boleto Aéreo Emitido",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Código de reserva: $bookingRef",
                            color = Color(0xFF38BDF8),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                HorizontalDivider(color = Color.White.copy(alpha = 0.12f))

                PriceRow("Origen", "${uiState.origin.city} (${uiState.origin.icaoCode})")
                PriceRow("Destino", "${uiState.destination.city} (${uiState.destination.icaoCode})")
                PriceRow("Aeronave", uiState.selectedTier.tierName)
                PriceRow("Duración est.", uiState.estimatedFlightTimeText)
                PriceRow("Pasajeros", uiState.passengers.toString())
                PriceRow("Total pagado", formatUsd(uiState.totalPriceUsd), highlight = true)

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onSendEmail,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF38BDF8),
                        contentColor = Color(0xFF050505)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MailOutline,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Enviar boleto por correo",
                        fontWeight = FontWeight.Bold
                    )
                }

                TextButton(
                    onClick = onClose,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = "Listo",
                        color = Color.White.copy(alpha = 0.80f),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryMetricItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.55f),
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun PriceRow(label: String, amount: String, highlight: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = if (highlight) Color.White else Color.White.copy(alpha = 0.70f),
            fontSize = if (highlight) 15.sp else 13.sp,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = amount,
            color = if (highlight) Color(0xFF38BDF8) else Color.White,
            fontSize = if (highlight) 17.sp else 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun SmallRoundActionButton(symbol: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
    ) {
        TextButton(
            onClick = onClick,
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            Text(text = symbol, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

private fun formatUsd(value: Double): String {
    return "$${"%,.0f".format(value)} USD"
}