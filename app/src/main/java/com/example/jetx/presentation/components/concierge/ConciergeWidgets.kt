package com.example.jetx.presentation.components.concierge

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.presentation.screen.concierge.ChatMessage
import com.example.jetx.presentation.screen.concierge.ChatSession

@Composable
fun ConciergeHeader(
    onOpenHistory: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(Color(0xFF141923))
                .border(1.dp, Color.White.copy(alpha = 0.08f), CircleShape)
                .clickable { onOpenHistory() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Menu, contentDescription = "Historial", tint = Color.White, modifier = Modifier.size(16.dp))
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF161B26))
                    .border(1.dp, Color.White.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Flight, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text("Jet X Concierge", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text("Asistencia Ejecutiva", color = Color.White.copy(alpha = 0.50f), fontSize = 10.sp)
            }
        }

        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(Color(0xFF141923))
                .clickable { onClose() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = Color.White.copy(alpha = 0.70f), modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun MonochromeMessageBubble(msg: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 260.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (msg.isFromUser) 16.dp else 4.dp,
                        bottomEnd = if (msg.isFromUser) 4.dp else 16.dp
                    )
                )
                .background(if (msg.isFromUser) Color.White else Color(0xFF141923))
                .border(
                    width = 1.dp,
                    color = if (msg.isFromUser) Color.Transparent else Color.White.copy(alpha = 0.06f),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Column {
                Text(
                    text = msg.text,
                    color = if (msg.isFromUser) Color.Black else Color.White,
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = msg.timestamp,
                    color = if (msg.isFromUser) Color.Black.copy(alpha = 0.5f) else Color.White.copy(alpha = 0.35f),
                    fontSize = 9.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
fun AttachmentOptionMonochrome(title: String, icon: ImageVector, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { onClick() }) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFF1A212E))
                .border(1.dp, Color.White.copy(alpha = 0.08f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = Color.White, modifier = Modifier.size(18.dp))
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(text = title, color = Color.White.copy(alpha = 0.70f), fontSize = 10.sp)
    }
}

@Composable
fun HistoryDrawerContent(
    sessions: List<ChatSession>,
    onClose: () -> Unit,
    onDeleteSession: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth(0.85f)
            .background(Color(0xFF0F141C))
            .border(1.dp, Color.White.copy(alpha = 0.08f))
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Historial Concierge", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = onClose) {
                Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        if (sessions.isEmpty()) {
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text("Sin conversaciones previas", color = Color.White.copy(alpha = 0.4f), fontSize = 12.sp)
            }
        } else {
            androidx.compose.foundation.lazy.LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(sessions.size) { idx ->
                    val session = sessions[idx]
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF141923))
                            .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(session.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            Text(session.date, color = Color.White.copy(alpha = 0.40f), fontSize = 10.sp)
                        }
                        IconButton(onClick = { onDeleteSession(session.id) }, modifier = Modifier.size(22.dp)) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "Eliminar", tint = Color(0xFFEF4444))
                        }
                    }
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF050505)
@Composable
fun ConciergeWidgetsPreview() {
    val sampleSessions = listOf(
        ChatSession("1", "Consulta Catering Miami", "Ayer"),
        ChatSession("2", "Itinerario KLAX a KJFK", "24 Oct")
    )
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ConciergeHeader(onOpenHistory = {}, onClose = {})
        AttachmentOptionMonochrome(
            title = "Catering VIP",
            icon = Icons.Default.Flight,
            onClick = {}
        )
        HistoryDrawerContent(
            sessions = sampleSessions,
            onClose = {},
            onDeleteSession = {}
        )
    }
}