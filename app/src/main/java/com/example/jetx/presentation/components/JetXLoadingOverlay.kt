package com.example.jetx.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// IMPORTACIÓN CRUCIAL: Reemplaza "com.example.jetx" por tu applicationId exacto si cambia
import com.example.jetx.R

@Composable
fun JetXLoadingOverlay(
    message: String = "Please wait..."
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.75f))
            .clickable(enabled = false) {}, // Bloquea toques en segundo plano
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .background(Color(0xFF303030), RoundedCornerShape(16.dp))
                .padding(24.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.loadingimage),
                contentDescription = "Cargando",
                contentScale = androidx.compose.ui.layout.ContentScale.Fit, //propiedad para escalado
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = message,
                color = Color.White,
                fontSize = 14.sp
            )
        }

    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun JetXLoadingOverlayPreview() {
    JetXLoadingOverlay(message = "Please wait...")
}
