package com.example.biliotecaandroidstudionueva.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.biliotecaandroidstudionueva.ui.components.ReservaCard
import com.example.biliotecaandroidstudionueva.ui.model.Reserva

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MisReservasScreen(
    reserva: Reserva,
    onVerReserva: (String, String, String) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mis Reservas") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                "📚 Lista de reservas activas",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            ReservaCard(
                reserva = reserva,
                onVerReservaClick = {
                    onVerReserva(reserva.nombreLibro, reserva.fechaReserva, reserva.codigoReserva)
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                color = Color(0xFFF3E8FF),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = Color(0xFF9333EA))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Aquí verás todas tus reservas activas.", color = Color(0xFF9333EA))
                }
            }
        }
    }
}