package com.example.jetx.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetx.R
import com.example.jetx.presentation.theme.ArchivoBlack


/**
 * Cabecera corporativa estándar para Jet X.
 * Mantiene la misma coordenada y tipografía y centrado en todas las pantallas.
 *
 * @param onNavigateBack Si no es null, dibuja el botón de regresar sin desfasar el centrado del logo.
 */
@Composable
fun JetXHeader(
    modifier: Modifier = Modifier,
    onNavigateBack: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(top = 10.dp, bottom = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        // 1. Botón de regreso opcional (anclado a la izquierda)
        if (onNavigateBack != null) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .align(Alignment.CenterStart)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF141923))
                    .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(12.dp))
                    .clickable { onNavigateBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Regresar",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // 2. Logo corporativo (siempre exactamente en el centro geométrico)
        Text(
            text = stringResource(id = R.string.register_header),
            fontFamily = ArchivoBlack,
            fontSize = 32.sp,
            color = Color.White
        )
    }
}
@Preview(showBackground = true, backgroundColor = 0xFF050505)
@Composable
fun JetXHeaderPreview() {
    JetXHeader(
        onNavigateBack = {}
    )
}