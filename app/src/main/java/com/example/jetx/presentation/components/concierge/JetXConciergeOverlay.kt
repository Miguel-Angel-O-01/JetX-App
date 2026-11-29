package com.example.jetx.presentation.components.concierge

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.jetx.presentation.components.concierge.*
import com.example.jetx.presentation.screen.concierge.ConciergeViewModel

@Composable
fun JetXConciergeOverlay(
    viewModel: ConciergeViewModel,
    onDismiss: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    val configuration = LocalConfiguration.current
    // Altura compacta (48% de pantalla) para no sofocar la vista
    val overlayHeight = configuration.screenHeightDp.dp * 0.48f

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.size - 1)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.65f))
                .statusBarsPadding()
                .imePadding()
                .padding(horizontal = 20.dp)
                .padding(top = 72.dp, bottom = 28.dp), // Eleva la tarjeta hacia arriba y resguarda la base
            contentAlignment = Alignment.TopCenter // Anclaje superior para evitar colisión con el teclado
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(overlayHeight)
                    .clip(RoundedCornerShape(26.dp))
                    .background(Color(0xFF0A0D14))
                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(26.dp))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {

                    // 1. Header modular
                    ConciergeHeader(
                        onOpenHistory = { viewModel.toggleHistoryDrawer(true) },
                        onClose = onDismiss
                    )

                    HorizontalDivider(color = Color.White.copy(alpha = 0.06f), thickness = 1.dp)

                    // 2. Chat Feed
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 10.dp)
                    ) {
                        items(uiState.messages, key = { it.id }) { msg ->
                            MonochromeMessageBubble(msg)
                        }
                        if (uiState.isThinking) {
                            item {
                                Text(
                                    text = "Concierge redactando...",
                                    color = Color.White.copy(alpha = 0.40f),
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                            }
                        }
                    }

                    // 3. Menú Expandible de Acciones '+'
                    AnimatedVisibility(
                        visible = uiState.isAttachmentMenuOpen,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF141923))
                                .border(1.dp, Color.White.copy(alpha = 0.06f), RoundedCornerShape(14.dp))
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            AttachmentOptionMonochrome("Agenda", Icons.Default.CalendarMonth) { viewModel.toggleAttachmentMenu(false) }
                            AttachmentOptionMonochrome("Contacto", Icons.Default.PersonAdd) { viewModel.toggleAttachmentMenu(false) }
                            AttachmentOptionMonochrome("Ubicación", Icons.Default.LocationOn) { viewModel.toggleAttachmentMenu(false) }
                            AttachmentOptionMonochrome("Catering", Icons.Default.Restaurant) { viewModel.toggleAttachmentMenu(false) }
                        }
                    }

                    // 4. Barra de Input Modular
                    ConciergeInputBar(
                        value = uiState.currentInput,
                        onValueChange = { viewModel.onInputChanged(it) },
                        isMenuOpen = uiState.isAttachmentMenuOpen,
                        onToggleMenu = { viewModel.toggleAttachmentMenu(!uiState.isAttachmentMenuOpen) },
                        onSend = { viewModel.sendMessage() }
                    )
                }

                // 5. Drawer lateral de historial
                AnimatedVisibility(
                    visible = uiState.isHistoryDrawerOpen,
                    enter = slideInHorizontally() + fadeIn(),
                    exit = slideOutHorizontally() + fadeOut(),
                    modifier = Modifier.fillMaxSize()
                ) {
                    HistoryDrawerContent(
                        sessions = uiState.historySessions,
                        onClose = { viewModel.toggleHistoryDrawer(false) },
                        onDeleteSession = { viewModel.deleteSession(it) }
                    )
                }
            }
        }
    }
}