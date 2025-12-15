package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.PaseadorDetalleViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPaseadoresScreen(
    viewModel: PaseadorDetalleViewModel = viewModel(),
    onDetalle: (Int) -> Unit
) {
    // CORRECCIÓN: Lectura correcta de StateFlow
    val paseadores by viewModel.paseadores.collectAsState()
    val error by viewModel.error.collectAsState()

    // Cargar datos al entrar (usando coordenadas de ejemplo)
    LaunchedEffect(Unit) {
        // NOTA: En producción, estas coordenadas deben obtenerse del servicio de ubicación del dispositivo
        viewModel.cargarPaseadoresCercanos(lat = 40.7128, lng = -74.0060)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Paseadores Cercanos") }) }) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            error?.let { msg ->
                Snackbar { Text("Error: $msg") }
            }

            if (paseadores.isEmpty() && error == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("Buscando paseadores activos...", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(8.dp)) {
                    items(paseadores) { paseador ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { onDetalle(paseador.id) }
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(paseador.name, style = MaterialTheme.typography.titleMedium)
                                Text("Rating: ${paseador.rating ?: "Nuevo"}/5", style = MaterialTheme.typography.bodyMedium)
                                Text("Costo/Hora: ${paseador.price_hour ?: "N/A"}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}