package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.PaseosPaseadorViewModel

// Corrección: Añadir la anotación
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaseoEnCursoScreen(
    paseoId: Int,
    viewModel: PaseosPaseadorViewModel = viewModel()
) {
    val error by viewModel.error.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Paseo en Curso #$paseoId") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text("Paseo Activo", style = MaterialTheme.typography.headlineSmall)

                Spacer(Modifier.height(16.dp))

                Text("Ubicación enviada: [Hora última actualización]", style = MaterialTheme.typography.bodySmall)
                Text("Se envía cada 3 minutos.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(Modifier.height(32.dp))

                OutlinedButton(onClick = { /* Lógica para subir foto */ }) {
                    Text("Subir Foto del Paseo")
                }
            }

            error?.let { msg ->
                Snackbar { Text("Error: $msg") }
                Spacer(Modifier.height(8.dp))
            }

            Button(
                onClick = { viewModel.finalizarPaseo(paseoId) },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("FINALIZAR PASEO")
            }
        }
    }
}