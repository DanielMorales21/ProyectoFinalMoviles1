package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.PaseosPaseadorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaseosPendientesScreen(
    viewModel: PaseosPaseadorViewModel = viewModel()
) {
    val pendientes by viewModel.pendientes.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarPendientes()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Solicitudes Pendientes") }) }) { padding ->
        if (pendientes.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No hay solicitudes de paseo pendientes.")
            }
        }

        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(pendientes) { paseo ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Paseo ID: ${paseo.id}", style = MaterialTheme.typography.titleMedium)

                        // CORRECCIÓN: Usamos 'pet' y el nombre (asumiendo que 'pet' no es nulo)
                        Text("Mascota: ${paseo.pet?.name ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)

                        // CORRECCIÓN: Usamos 'scheduled_at' en lugar de 'fecha'
                        Text("Programado para: ${paseo.scheduled_at}", style = MaterialTheme.typography.bodySmall)

                        Spacer(Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { viewModel.aceptarPaseo(paseo.id) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Aceptar")
                            }
                            OutlinedButton(
                                onClick = { viewModel.rechazarPaseo(paseo.id) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Rechazar")
                            }
                        }
                    }
                }
            }
        }

        error?.let { msg ->
            Snackbar { Text("Error: $msg") }
        }
    }
}