package com.example.jetx.presentation.screen.services

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetx.presentation.components.BottomNavTab
import com.example.jetx.presentation.components.JetXFloatingBottomBar
import com.example.jetx.presentation.components.JetXHeader
import com.example.jetx.presentation.components.services.ServiceCardItem

@Composable
fun ServicesScreen(
    onTabSelected: (BottomNavTab) -> Unit = {},
    onCreatePackageClick: () -> Unit = {},
    viewModel: ServicesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val displayedServices = remember(uiState.selectedCategory, uiState.services) {
        when (uiState.selectedCategory) {
            ServiceCategoryType.ALL, ServiceCategoryType.PACKAGES -> uiState.services
            else -> uiState.services.filter { it.category == uiState.selectedCategory }
        }
    }

    // 1. Contenedor principal con fondo oscuro y protección de status bar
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
            // 2. Cabecera corporativa Jet X unificada
            JetXHeader()

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Barra de Acción Estilo Cápsula VIP (con weight para proteger "Crear")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF1E2124).copy(alpha = 0.90f))
                    .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(50))
                    .clickable { onCreatePackageClick() }
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlightTakeoff,
                            contentDescription = null,
                            tint = Color(0xFF38BDF8),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Configurar paquete a medida",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Crear",
                        color = Color(0xFF38BDF8),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 4. Fila de Filtros / Categorías
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(ServiceCategoryType.values()) { category ->
                    val isSelected = category == uiState.selectedCategory
                    val isPackageButton = category == ServiceCategoryType.PACKAGES

                    Box(
                        modifier = Modifier
                            .height(38.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                when {
                                    isSelected -> Color.White
                                    isPackageButton -> Color(0xFF141923)
                                    else -> Color(0xFF0F1522)
                                }
                            )
                            .border(
                                1.dp,
                                when {
                                    isSelected -> Color.White
                                    isPackageButton -> Color(0xFF38BDF8).copy(alpha = 0.4f)
                                    else -> Color.White.copy(alpha = 0.08f)
                                },
                                RoundedCornerShape(50)
                            )
                            .clickable {
                                if (isPackageButton) onCreatePackageClick() else viewModel.selectCategory(category)
                            }
                            .padding(horizontal = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (isPackageButton) {
                                Text(
                                    text = "P",
                                    color = if (isSelected) Color.Black else Color(0xFF38BDF8),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                            Text(
                                text = category.label,
                                color = if (isSelected) Color.Black else Color.White.copy(alpha = 0.85f),
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 5. Título de sección ("Experiencias a bordo")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Experiencias a bordo",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${displayedServices.size} disponibles",
                    color = Color.White.copy(alpha = 0.40f),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 6. Catálogo de Tarjetas de Servicios
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 90.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(displayedServices, key = { it.id }) { service ->
                    ServiceCardItem(
                        item = service,
                        onToggleSelect = { viewModel.toggleServiceSelection(service.id) }
                    )
                }
            }
        }

        // 7. Barra Flotante Inferior fija sobre el Box principal
        JetXFloatingBottomBar(
            selectedTab = BottomNavTab.SERVICIOS,
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 12.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF050505)
@Composable
fun ServicesScreenPreview() {
    ServicesScreen()
}