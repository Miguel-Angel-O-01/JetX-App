package com.example.jetx.presentation.screen.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetx.R
import com.example.jetx.data.model.DetailModalData
import com.example.jetx.domain.model.DestinationItem
import com.example.jetx.domain.model.EventItem
import com.example.jetx.domain.model.ServiceOptionItem
import com.example.jetx.presentation.components.*
import com.example.jetx.presentation.components.booking.FlightHudCard
import com.example.jetx.presentation.components.booking.GlobeSearchHeader
import com.example.jetx.presentation.components.booking.JetTierOption
import com.example.jetx.presentation.components.booking.JetXFlightPlanningSheet
import com.example.jetx.presentation.screen.ordersummary.OrderSummaryScreen
import com.example.jetx.presentation.screen.ordersummary.OrderSummaryViewModel
import com.example.jetx.presentation.theme.JetXTheme

@Composable
fun BookingScreen(
    onNavigateBack: () -> Unit = {},
    selectedTab: BottomNavTab = BottomNavTab.INICIO,
    onTabSelected: (BottomNavTab) -> Unit = {},
    viewModel: BookingViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current
    val globeHeight = configuration.screenHeightDp.dp * 0.65f
    var isPlanningSheetOpen by remember { mutableStateOf(false) }
    var chosenTier by remember { mutableStateOf<JetTierOption?>(null) }

    var selectedDetailItem by remember { mutableStateOf<DetailModalData?>(null) }

    var originInput by remember { mutableStateOf("") }
    var destinationInput by remember { mutableStateOf("") }

    val destinations = remember {
        listOf(
            DestinationItem("1", "Londres", "Reino Unido", "EGLF", "8h 15m", "Gulfstream G600", R.drawable.londres),
            DestinationItem("2", "Nueva York", "Estados Unidos", "KTEB", "2h 45m", "Phenom 300E", R.drawable.new_york),
            DestinationItem("3", "Singapur", "Singapur", "WSSL", "16h 30m", "Global 7500", R.drawable.singapur),
            DestinationItem("4", "Dubái", "EAU", "OMDB", "13h 10m", "Citation Longitude", R.drawable.dubai)
        )
    }

    val vipEvents = remember {
        listOf(
            EventItem("e1", "Gran Premio F1 Mónaco", "Aterrizaje en Niza + transfer en helicóptero", "Mónaco", "FÓRMULA 1", R.drawable.f1_monaco),
            EventItem("e2", "Art Basel Miami", "Acceso exclusivo FBO Opa-Locka VIP Lounge", "Miami, FL", "ARTE & CULTURA", R.drawable.artbaselcard),
            EventItem("e3", "World Economic Forum", "Vuelo privado directo a Zúrich + escolta", "Davos, Suiza", "NEGOCIOS", R.drawable.wfecard)
        )
    }

    val vipServices = remember {
        listOf(
            ServiceOptionItem(
                id = "s1",
                title = "Empty Legs VIP",
                description = "Ahorra hasta 65% en vuelos de reposicionamiento vacíos.",
                tag = "TARIFA SMART",
                imageResId = R.drawable.emptyleg
            ),
            ServiceOptionItem(
                id = "s2",
                title = "Traslado Puerta a Pista",
                description = "Mercedes Maybach privado directo a la rampa del FBO.",
                tag = "CHAUFFEUR",
                imageResId = R.drawable.trasport_airway
            ),
            ServiceOptionItem(
                id = "s3",
                title = "Catering Michelin",
                description = "Degustación de caviar y alta gastronomía a bordo.",
                tag = "GOURMET",
                imageResId = R.drawable.catering
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .statusBarsPadding()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            item {
                GlobeSearchHeader(
                    uiState = uiState,
                    globeHeight = globeHeight,
                    originInput = originInput,
                    destinationInput = destinationInput,
                    onOpenPlanningSheet = { isPlanningSheetOpen = true },
                    onFlightTapped = { flightId -> viewModel.onFlightTapped(flightId) }
                )
                Spacer(modifier = Modifier.height(20.dp))
            }

            if (uiState.selectedBackgroundFlightId != null) {
                item {
                    val tappedFlight = uiState.backgroundFlights.find { it.id == uiState.selectedBackgroundFlightId }
                    if (tappedFlight != null) {
                        FlightHudCard(
                            flight = tappedFlight,
                            onDismiss = { viewModel.dismissFlightHud() },
                            onActionClick = { }
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-20).dp)
                        .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                        .background(Color(0xFF050505))
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.10f),
                            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                        )
                        .padding(top = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Color.White.copy(alpha = 0.28f))
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        DestinationsSection(
                            destinations = destinations,
                            onDestinationClick = { item ->
                                selectedDetailItem = DetailModalData(
                                    categoryTitle = "Destinos",
                                    title = "${item.city}, ${item.country}",
                                    subtitle = "Terminal FBO: ${item.icaoCode} • Tiempo: ${item.estimatedFlightHours}",
                                    description = "Conexión directa sin esperas comerciales hacia la terminal privada de ${item.city}. Manejo VIP de equipaje, rampa directa y acceso exclusivo a salas ejecutivas.",
                                    specifications = listOf(
                                        "Aeronave sugerida" to item.recommendedJet,
                                        "Tiempo estimado" to item.estimatedFlightHours,
                                        "Código ICAO" to item.icaoCode,
                                        "Aduana" to "FBO Express Prioritario"
                                    ),
                                    actionButtonText = "Configurar vuelo a ${item.city}",
                                    imageResId = item.imageResId
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        VipEventsSection(
                            events = vipEvents,
                            onEventClick = { event ->
                                selectedDetailItem = DetailModalData(
                                    categoryTitle = "Eventos",
                                    title = event.title,
                                    subtitle = "${event.location} • ${event.tag}",
                                    description = "${event.subtitle}. Slot de aterrizaje prioritario reservado y logística aérea/terrestre directamente en el recinto.",
                                    specifications = listOf(
                                        "Categoría" to event.tag,
                                        "Ubicación" to event.location,
                                        "Acceso" to "VIP Pass & Helipuerto"
                                    ),
                                    actionButtonText = "Reservar acceso",
                                    imageResId = event.imageResId
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        VipServicesSection(
                            services = vipServices,
                            onServiceClick = { service ->
                                selectedDetailItem = DetailModalData(
                                    categoryTitle = "Servicios",
                                    title = service.title,
                                    subtitle = service.tag,
                                    description = "${service.description} Concierge dedicado disponible las 24 horas para personalizar su experiencia a bordo.",
                                    specifications = listOf(
                                        "Modalidad" to service.tag,
                                        "Disponibilidad" to "Inmediata / On-Demand"
                                    ),
                                    actionButtonText = "Añadir a mi itinerario",
                                    imageResId = service.imageResId
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }

        JetXFloatingBottomBar(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 12.dp)
        )

        selectedDetailItem?.let { modalData ->
            JetXDetailModal(
                data = modalData,
                onDismiss = { selectedDetailItem = null },
                onActionClick = { }
            )
        }

        if (isPlanningSheetOpen) {
            JetXFlightPlanningSheet(
                originText = originInput,
                destinationText = destinationInput,
                availableAirports = uiState.availableAirports,
                onOriginChange = { originInput = it },
                onDestinationChange = { destinationInput = it },
                onSelectOriginAirport = { airport ->
                    originInput = "${airport.city.take(14)} (${airport.icaoCode})"
                    viewModel.selectOrigin(airport)
                },
                onSelectDestinationAirport = { airport ->
                    destinationInput = "${airport.city.take(14)} (${airport.icaoCode})"
                    viewModel.selectDestination(airport)
                },
                onSwapDestinations = {
                    val temp = originInput
                    originInput = destinationInput
                    destinationInput = temp
                    viewModel.swapOriginAndDestination()
                },
                onSelectTier = { selectedTier ->
                    chosenTier = selectedTier
                    isPlanningSheetOpen = false
                },
                onDismiss = { isPlanningSheetOpen = false }
            )
        }

        chosenTier?.let { tier ->
            val summaryViewModel = remember(
                tier.id,
                uiState.selectedOrigin.id,
                uiState.selectedDestination.id
            ) {
                OrderSummaryViewModel(
                    origin = uiState.selectedOrigin,
                    destination = uiState.selectedDestination,
                    selectedTier = tier
                )
            }
            val summaryState by summaryViewModel.uiState.collectAsState()

            OrderSummaryScreen(
                uiState = summaryState,
                aircraftBannerRes = R.drawable.g600,
                onBack = { chosenTier = null },
                onIncrementPassengers = summaryViewModel::incrementPassengers,
                onDecrementPassengers = summaryViewModel::decrementPassengers,
                onConfirmOrder = {
                     summaryViewModel.confirmOrder()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookingScreenPreview() {
    JetXTheme {
        BookingScreen()
    }
}