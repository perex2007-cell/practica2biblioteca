package com.example.biliotecaandroidstudionueva.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RenovarReservaScreen(
    fechaActual: String,
    onVolver: () -> Unit,
    onConfirmar: (String) -> Unit
) {
    var nuevaFecha by remember { mutableStateOf("30/06/2026") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Renovar Reserva") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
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
            Text("Reserva Actual: $fechaActual")
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = nuevaFecha,
                onValueChange = { nuevaFecha = it },
                label = { Text("Nueva Fecha") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { onConfirmar(nuevaFecha) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF97316))
            ) {
                Icon(Icons.Default.Check, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Confirmar Renovación")
            }
        }
    }
}