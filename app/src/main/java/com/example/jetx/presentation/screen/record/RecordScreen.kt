package com.example.jetx.presentation.screen.record

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetx.presentation.components.BottomNavTab
import com.example.jetx.presentation.components.JetXFloatingBottomBar
import com.example.jetx.presentation.components.JetXRecordCard
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetx.R
import com.example.jetx.presentation.theme.ArchivoBlack
import com.example.jetx.presentation.components.JetXHeader

@Composable
fun RecordScreen(
    onNavigateBack: () -> Unit = {},
    onTabSelected: (BottomNavTab) -> Unit = {},
    viewModel: RecordViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Filtro de vuelos en memoria
    val filteredFlights = remember(uiState.flights, uiState.selectedFilter) {
        when (uiState.selectedFilter) {
            RecordFilter.TODAS -> uiState.flights
            RecordFilter.CHARTER -> uiState.flights.filter { !it.isEmptyLeg }
            RecordFilter.EMPTY_LEGS -> uiState.flights.filter { it.isEmptyLeg }
        }
    }

    // Agrupación por fechas (ej: "28 Sep", "4 Sep")
    val groupedFlights = remember(filteredFlights) {
        filteredFlights.groupBy { it.formattedDate }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            // 1. Logo corporativo Jet X unificado arriba (sin flecha atrás)
            JetXHeader()

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Título de la sección
            Text(
                text = "Historial de solicitudes",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Píldoras de filtrado superior
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(RecordFilter.values()) { filter ->
                    val isSelected = filter == uiState.selectedFilter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (isSelected) Color.White else Color(0xFF141923))
                            .border(
                                1.dp,
                                if (isSelected) Color.White else Color.White.copy(alpha = 0.12f),
                                RoundedCornerShape(50)
                            )
                            .clickable { viewModel.onFilterSelected(filter) }
                            .padding(horizontal = 18.dp, vertical = 9.dp)
                    ) {
                        Text(
                            text = filter.label,
                            color = if (isSelected) Color.Black else Color.White,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 4. Lista de vuelos o estado vacío (Empty State)
            if (filteredFlights.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .background(Color(0xFF141923)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Flight,
                                contentDescription = null,
                                tint = Color.White.copy(alpha = 0.30f),
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Aún no tienes vuelos registrados",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Tus reservas y solicitudes aparecerán aquí automáticamente.",
                            color = Color.White.copy(alpha = 0.50f),
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = 90.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    groupedFlights.forEach { (dateHeader, itemsInDate) ->
                        // Encabezado de fecha (ej: "28 Sep")
                        item {
                            Text(
                                text = dateHeader,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)
                            )
                        }
                        // Tarjetas de vuelos para esa fecha
                        items(itemsInDate, key = { it.id }) { flight ->
                            JetXRecordCard(item = flight)
                        }
                    }
                }
            }
        }

        // 5. Barra Flotante Inferior fija
        JetXFloatingBottomBar(
            selectedTab = BottomNavTab.ACTIVIDAD,
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 12.dp)
        )
    }
}
@Preview(showBackground = true)
@Composable
fun RecordScreenPreview() {
    RecordScreen()
}