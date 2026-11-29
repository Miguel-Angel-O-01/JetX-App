package com.example.jetx.presentation.components.booking

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightLand
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.R
import com.example.jetx.presentation.screen.booking.Airport

enum class FlightModality(val label: String) {
    CHARTER("Chárter"),
    EMPTY_LEG("Empty Leg")
}

data class JetTierOption(
    val id: String,
    val tierName: String,
    val priceRange: String,
    @DrawableRes val jetSilhouetteRes: Int? = null
)

private enum class ActiveField {
    NONE, ORIGIN, DESTINATION
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JetXFlightPlanningSheet(
    originText: String,
    destinationText: String,
    availableAirports: List<Airport> = emptyList(),
    onOriginChange: (String) -> Unit = {},
    onDestinationChange: (String) -> Unit = {},
    onSelectOriginAirport: (Airport) -> Unit = {},
    onSelectDestinationAirport: (Airport) -> Unit = {},
    onSwapDestinations: () -> Unit,
    onSelectTier: (JetTierOption) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedModality by remember { mutableStateOf(FlightModality.CHARTER) }
    var selectedTierId by remember { mutableStateOf("tier_premiere") }
    var activeField by remember { mutableStateOf(ActiveField.NONE) }

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )

    var originFieldValue by remember {
        mutableStateOf(TextFieldValue(originText, TextRange(originText.length)))
    }
    var destinationFieldValue by remember {
        mutableStateOf(TextFieldValue(destinationText, TextRange(destinationText.length)))
    }

    LaunchedEffect(originText) {
        if (originText != originFieldValue.text) {
            originFieldValue = TextFieldValue(originText, TextRange(originText.length))
        }
    }

    LaunchedEffect(destinationText) {
        if (destinationText != destinationFieldValue.text) {
            destinationFieldValue = TextFieldValue(destinationText, TextRange(destinationText.length))
        }
    }

    LaunchedEffect(activeField) {
        if (activeField != ActiveField.NONE) {
            runCatching { sheetState.expand() }
        }
    }

    val jetTiers = remember {
        listOf(
            JetTierOption("tier_premiere", "JetX Premiere", "$90,000 - $110,000", R.drawable.test),
            JetTierOption("tier_gold", "JetX Gold", "$120,000 - $190,000", R.drawable.test),
            JetTierOption("tier_platinum", "JetX Platinum", "$220,000 - $390,000", R.drawable.test),
            JetTierOption("tier_black", "JetX Black", "$350,000 - $490,000", R.drawable.test)
        )
    }

    val queryText = when (activeField) {
        ActiveField.ORIGIN -> originFieldValue.text
        ActiveField.DESTINATION -> destinationFieldValue.text
        ActiveField.NONE -> ""
    }.trim().lowercase()

    val filteredAirports = remember(queryText, availableAirports, activeField) {
        if (activeField == ActiveField.NONE || availableAirports.isEmpty()) {
            emptyList()
        } else if (queryText.isBlank()) {
            availableAirports.take(3)
        } else {
            availableAirports.filter { airport ->
                airport.icaoCode.lowercase().contains(queryText) ||
                        airport.city.lowercase().contains(queryText) ||
                        airport.name.lowercase().contains(queryText) ||
                        airport.country.lowercase().contains(queryText)
            }.take(3)
        }
    }

    val showSearchPanel = activeField != ActiveField.NONE

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFF0A0C10).copy(alpha = 0.96f),
        scrimColor = Color.Black.copy(alpha = 0.50f),
        shape = RoundedCornerShape(topStart = 34.dp, topEnd = 34.dp),
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 8.dp)
                    .width(44.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.85f))
            )
        },
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Planifica tu vuelo",
                color = Color.White.copy(alpha = 0.80f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.08f))
                    .padding(horizontal = 14.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Chárter",
                    color = if (selectedModality == FlightModality.CHARTER) Color.White else Color.White.copy(alpha = 0.40f),
                    fontSize = 11.sp,
                    fontWeight = if (selectedModality == FlightModality.CHARTER) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier.clickable { selectedModality = FlightModality.CHARTER }
                )
                Text(
                    text = "  |  ",
                    color = Color.White.copy(alpha = 0.35f),
                    fontSize = 11.sp
                )
                Text(
                    text = "Empty Leg",
                    color = if (selectedModality == FlightModality.EMPTY_LEG) Color.White else Color.White.copy(alpha = 0.40f),
                    fontSize = 11.sp,
                    fontWeight = if (selectedModality == FlightModality.EMPTY_LEG) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier.clickable { selectedModality = FlightModality.EMPTY_LEG }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(22.dp))
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlightTakeoff,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.70f),
                            modifier = Modifier.size(16.dp)
                        )
                        Column(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            repeat(3) {
                                Box(
                                    modifier = Modifier
                                        .size(2.dp)
                                        .background(Color.White.copy(alpha = 0.35f), CircleShape)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.FlightLand,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.70f),
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        BasicTextField(
                            value = originFieldValue,
                            onValueChange = { newValue ->
                                activeField = ActiveField.ORIGIN
                                originFieldValue = newValue
                                onOriginChange(newValue.text)
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            cursorBrush = SolidColor(Color.White),
                            decorationBox = { innerTextField ->
                                if (originFieldValue.text.isEmpty()) {
                                    Text(
                                        text = "¿Cuál es tu origen?",
                                        color = Color.White.copy(alpha = 0.35f),
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                innerTextField()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { activeField = ActiveField.ORIGIN }
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            HorizontalDivider(
                                modifier = Modifier.weight(1f),
                                color = Color.White.copy(alpha = 0.25f),
                                thickness = 1.dp
                            )

                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .clickable {
                                        activeField = ActiveField.NONE
                                        onSwapDestinations()
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FlightTakeoff,
                                    contentDescription = "Intercambiar",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .size(17.dp)
                                        .rotate(45f)
                                )
                            }
                        }

                        BasicTextField(
                            value = destinationFieldValue,
                            onValueChange = { newValue ->
                                activeField = ActiveField.DESTINATION
                                destinationFieldValue = newValue
                                onDestinationChange(newValue.text)
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            cursorBrush = SolidColor(Color.White),
                            decorationBox = { innerTextField ->
                                if (destinationFieldValue.text.isEmpty()) {
                                    Text(
                                        text = "¿Hacia dónde vas?",
                                        color = Color.White.copy(alpha = 0.35f),
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                innerTextField()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { activeField = ActiveField.DESTINATION }
                        )
                    }
                }
            }

            if (showSearchPanel) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFF121722))
                        .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(18.dp))
                        .padding(vertical = 6.dp)
                ) {
                    if (filteredAirports.isEmpty()) {
                        Text(
                            text = "No se encontraron aeropuertos para \"$queryText\"",
                            color = Color.White.copy(alpha = 0.60f),
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    } else {
                        filteredAirports.forEach { airport ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        val selectedLabel = "${airport.city} (${airport.icaoCode})"
                                        val updatedValue = TextFieldValue(
                                            text = selectedLabel,
                                            selection = TextRange(selectedLabel.length)
                                        )
                                        if (activeField == ActiveField.ORIGIN) {
                                            originFieldValue = updatedValue
                                            onOriginChange(selectedLabel)
                                            onSelectOriginAirport(airport)
                                        } else {
                                            destinationFieldValue = updatedValue
                                            onDestinationChange(selectedLabel)
                                            onSelectDestinationAirport(airport)
                                        }
                                        activeField = ActiveField.NONE
                                    }
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = airport.name,
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${airport.city} • ${airport.icaoCode}",
                                        color = Color(0xFF38BDF8),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = if (showSearchPanel) 115.dp else 290.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(jetTiers, key = { it.id }) { tier ->
                    val isSelected = tier.id == selectedTierId

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (isSelected) Color(0xFF141924) else Color(0xFF0F1218).copy(alpha = 0.60f)
                            )
                            .border(
                                width = 1.dp,
                                color = if (isSelected) Color.White.copy(alpha = 0.35f) else Color.White.copy(alpha = 0.05f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                selectedTierId = tier.id
                                onSelectTier(tier)
                            }
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            if (tier.jetSilhouetteRes != null) {
                                Image(
                                    painter = painterResource(id = tier.jetSilhouetteRes),
                                    contentDescription = tier.tierName,
                                    modifier = Modifier
                                        .width(78.dp)
                                        .height(36.dp),
                                    contentScale = ContentScale.Fit
                                )
                            } else {
                                Box(modifier = Modifier.size(60.dp, 30.dp))
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = tier.tierName,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = tier.priceRange,
                                    color = Color.White.copy(alpha = 0.70f),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}