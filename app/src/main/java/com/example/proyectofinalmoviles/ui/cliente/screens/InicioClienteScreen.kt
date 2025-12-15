package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioClienteScreen(
    onMascotas: () -> Unit,
    onPaseos: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Inicio Cliente") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Bienvenido, Dueño de Mascota", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(32.dp))

            // Tarjeta/Botón para Mis Mascotas
            Button(
                onClick = onMascotas,
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Text("Mis Mascotas", style = MaterialTheme.typography.titleMedium)
            }

            Spacer(Modifier.height(16.dp))

            // Tarjeta/Botón para Paseos
            Button(
                onClick = onPaseos,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Paseos y Monitoreo", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}