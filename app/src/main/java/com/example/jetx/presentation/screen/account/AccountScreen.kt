package com.example.jetx.presentation.screen.account

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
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
import com.example.jetx.presentation.components.AccountQuickActionCard
import com.example.jetx.presentation.components.AccountSettingRow
import com.example.jetx.presentation.components.BottomNavTab
import com.example.jetx.presentation.components.JetXFloatingBottomBar
import com.example.jetx.presentation.components.JetXHeader

@Composable
fun AccountScreen(
    onNavigateBack: () -> Unit = {},
    onTabSelected: (BottomNavTab) -> Unit = {},
    onNavigateToWallet: () -> Unit = {},
    onNavigateToSecurity: () -> Unit = {},
    onNavigateToInbox: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onLogout: () -> Unit = {},
    viewModel: AccountViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp) // Margen limpio que evita tocar los bordes
                .verticalScroll(scrollState)
                .padding(bottom = 110.dp), // Resguardo para la barra flotante
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Logo corporativo Jet X arriba
            JetXHeader()

            Spacer(modifier = Modifier.height(18.dp))

            // 2. Cabecera VIP: Usuario + Avatar + Rating
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = uiState.fullName,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.3.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF161E2D))
                            .border(1.dp, Color(0xFFF59E0B).copy(alpha = 0.30f), RoundedCornerShape(50))
                            .padding(horizontal = 10.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = uiState.ratingText,
                            color = Color(0xFFF59E0B),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Avatar circular estético
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0F1522))
                        .border(1.5.dp, Color.White.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Avatar",
                        tint = Color.White.copy(alpha = 0.85f),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. Tarjeta Selector Business / Personal
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF0F1522))
                    .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
                    .clickable {
                        val next = if (uiState.activeProfile == ProfileType.BUSINESS) ProfileType.PERSONAL else ProfileType.BUSINESS
                        viewModel.switchProfile(next)
                    }
                    .padding(horizontal = 18.dp, vertical = 16.dp)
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
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF38BDF8).copy(alpha = 0.12f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (uiState.activeProfile == ProfileType.BUSINESS) Icons.Default.BusinessCenter else Icons.Default.Person,
                                contentDescription = null,
                                tint = Color(0xFF38BDF8),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "${uiState.activeProfile.label} • ${uiState.activeProfile.badge}",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Toca para alternar perfil de facturación",
                                color = Color.White.copy(alpha = 0.50f),
                                fontSize = 11.sp
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.60f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 4. Matriz 2x2 de accesos directos
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AccountQuickActionCard(
                    title = "Concierge",
                    icon = Icons.Default.SupportAgent,
                    onClick = onNavigateToHelp,
                    modifier = Modifier.weight(1f)
                )
                AccountQuickActionCard(
                    title = "Billetera",
                    icon = Icons.Default.AccountBalanceWallet,
                    onClick = onNavigateToWallet,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AccountQuickActionCard(
                    title = "Seguridad",
                    icon = Icons.Default.Security,
                    onClick = onNavigateToSecurity,
                    modifier = Modifier.weight(1f)
                )
                AccountQuickActionCard(
                    title = "Bandeja",
                    icon = Icons.Default.Email,
                    onClick = onNavigateToInbox,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 5. Configuración y Ajustes Legales
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "GESTIÓN CORPORATIVA Y LEGAL",
                    color = Color.White.copy(alpha = 0.40f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            AccountSettingRow(
                title = "Delegados de vuelo",
                subtitle = "Asistentes autorizados a coordinar chárters",
                icon = Icons.Default.Badge,
                trailingBadge = "${uiState.delegateCount} activo",
                onClick = { /* Próxima pantalla */ }
            )

            AccountSettingRow(
                title = "Documentación aeronáutica",
                subtitle = "Pasaportes y visas para manifiestos de vuelo",
                icon = Icons.Default.FolderShared,
                onClick = { /* Próxima pantalla */ }
            )

            AccountSettingRow(
                title = "Términos y condiciones chárter",
                subtitle = "Regulaciones ICAO y políticas de cancelación",
                icon = Icons.Default.Gavel,
                onClick = { /* Próxima pantalla */ }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 6. Botón de Cerrar Sesión
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF261014))
                    .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.25f), RoundedCornerShape(18.dp))
                    .clickable { viewModel.logout(onLogout) }
                    .padding(vertical = 15.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Logout,
                        contentDescription = null,
                        tint = Color(0xFFEF4444),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Cerrar sesión",
                        color = Color(0xFFEF4444),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // 7. Barra Flotante Inferior
        JetXFloatingBottomBar(
            selectedTab = BottomNavTab.CUENTA,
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
fun AccountScreenPreview() {
    AccountScreen()
}