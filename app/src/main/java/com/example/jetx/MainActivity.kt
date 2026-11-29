package com.example.jetx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetx.data.session.SessionManager
import com.example.jetx.presentation.components.BottomNavTab
import com.example.jetx.presentation.components.concierge.JetXConciergeOverlay
import com.example.jetx.presentation.components.concierge.JetXDraggableConciergeBubble
import com.example.jetx.presentation.screen.account.AccountScreen
import com.example.jetx.presentation.screen.booking.BookingScreen
import com.example.jetx.presentation.screen.concierge.ConciergeViewModel
import com.example.jetx.presentation.screen.home.HomeScreen
import com.example.jetx.presentation.screen.login.LoginScreen
import com.example.jetx.presentation.screen.record.RecordScreen
import com.example.jetx.presentation.screen.register.RegisterScreen
import com.example.jetx.presentation.screen.services.ServicesScreen
import com.example.jetx.presentation.theme.JetXTheme

enum class AppDestination {
    HOME,
    LOGIN,
    REGISTER,
    MAIN_APP
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetXTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF050505))
                ) {
                    var currentDestination by remember { mutableStateOf(AppDestination.HOME) }
                    // Guarda el origen para saber si regresar a HOME o a LOGIN
                    var registerOrigin by remember { mutableStateOf(AppDestination.HOME) }

                    // ==============================================================
                    // INTERCEPTOR DEL BOTÓN FÍSICO / GESTO DE ATRÁS DEL DISPOSITIVO
                    // ==============================================================
                    BackHandler(enabled = currentDestination != AppDestination.HOME) {
                        when (currentDestination) {
                            AppDestination.LOGIN -> currentDestination = AppDestination.HOME
                            AppDestination.REGISTER -> currentDestination = registerOrigin
                            AppDestination.MAIN_APP -> currentDestination = AppDestination.HOME
                            AppDestination.HOME -> { /* Sale de la app naturalmente */ }
                        }
                    }

                    when (currentDestination) {
                        AppDestination.HOME -> {
                            HomeScreen(
                                onNavigateToLogin = { currentDestination = AppDestination.LOGIN },
                                onNavigateToRegister = {
                                    registerOrigin = AppDestination.HOME
                                    currentDestination = AppDestination.REGISTER
                                },
                                onContinueAsGuest = {
                                    SessionManager.enterGuestMode()
                                    currentDestination = AppDestination.MAIN_APP
                                }
                            )
                        }
                        AppDestination.LOGIN -> {
                            LoginScreen(
                                onLoginSuccess = {
                                    SessionManager.exitGuestMode()
                                    currentDestination = AppDestination.MAIN_APP
                                },
                                onNavigateToRegister = {
                                    registerOrigin = AppDestination.LOGIN
                                    currentDestination = AppDestination.REGISTER
                                }
                            )
                        }
                        AppDestination.REGISTER -> {
                            RegisterScreen(
                                // Al cancelar, regresa al origen (si vino de Home va a Home, si vino de Login va a Login)
                                onNavigateBack = { currentDestination = registerOrigin },
                                onRegisterSuccess = {
                                    SessionManager.exitGuestMode()
                                    currentDestination = AppDestination.MAIN_APP
                                }
                            )
                        }
                        AppDestination.MAIN_APP -> {
                            MainAppScaffold(
                                onLogout = { currentDestination = AppDestination.HOME }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainAppScaffold(
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    conciergeViewModel: ConciergeViewModel = viewModel()
) {
    var currentTab by remember { mutableStateOf(BottomNavTab.INICIO) }
    var showConciergeOverlay by remember { mutableStateOf(false) }

    // Si el usuario está en Opciones, Historial o Cuenta y pulsa Atrás en el teléfono, vuelve a Inicio
    BackHandler(enabled = currentTab != BottomNavTab.INICIO) {
        currentTab = BottomNavTab.INICIO
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(if (currentTab == BottomNavTab.INICIO) Modifier else Modifier.matchParentSize())
        ) {
            if (currentTab == BottomNavTab.INICIO) {
                BookingScreen(
                    selectedTab = currentTab,
                    onTabSelected = { currentTab = it }
                )
            }
        }

        when (currentTab) {
            BottomNavTab.SERVICIOS -> {
                ServicesScreen(
                    onTabSelected = { currentTab = it },
                    onCreatePackageClick = { /* Próximo modal de paquetes */ }
                )
            }
            BottomNavTab.ACTIVIDAD -> {
                RecordScreen(
                    onNavigateBack = { currentTab = BottomNavTab.INICIO },
                    onTabSelected = { currentTab = it }
                )
            }
            BottomNavTab.CUENTA -> {
                AccountScreen(
                    onNavigateBack = { currentTab = BottomNavTab.INICIO },
                    onTabSelected = { currentTab = it },
                    onNavigateToHelp = { showConciergeOverlay = true },
                    onLogout = onLogout
                )
            }
            BottomNavTab.INICIO -> Unit
        }

        if (currentTab == BottomNavTab.INICIO || currentTab == BottomNavTab.SERVICIOS) {
            JetXDraggableConciergeBubble(
                onClick = { showConciergeOverlay = true }
            )
        }

        if (showConciergeOverlay) {
            JetXConciergeOverlay(
                viewModel = conciergeViewModel,
                onDismiss = { showConciergeOverlay = false }
            )
        }
    }
}