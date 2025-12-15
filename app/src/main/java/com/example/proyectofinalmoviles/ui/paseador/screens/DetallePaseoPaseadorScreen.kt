package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.PaseosPaseadorViewModel

// Corrección: Añadir la anotación
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePaseoPaseadorScreen(
    paseoId: Int,
    onIniciar: () -> Unit,
    viewModel: PaseosPaseadorViewModel = viewModel()
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalle Paseo #$paseoId") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Detalles de la Mascota", style = MaterialTheme.typography.titleMedium)
            Text("Nombre: [Nombre Mascota]", style = MaterialTheme.typography.bodyMedium)
            Text("Tipo: [Tipo Mascota]", style = MaterialTheme.typography.bodyMedium)
            Text("Notas: [Notas sobre la mascota]", style = MaterialTheme.typography.bodyMedium)

            HorizontalDivider()

            Text("Detalles del Paseo", style = MaterialTheme.typography.titleMedium)
            Text("Fecha: [Fecha] | Hora: [Hora]", style = MaterialTheme.typography.bodyMedium)

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.iniciarPaseo(paseoId)
                    onIniciar()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("MARCAR COMO EN CURSO")
            }
        }
    }
}