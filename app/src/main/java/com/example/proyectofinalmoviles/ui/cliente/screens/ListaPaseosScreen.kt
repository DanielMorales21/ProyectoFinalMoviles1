package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.PaseosClienteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPaseosScreen(
    viewModel: PaseosClienteViewModel = viewModel(),
    onDetalle: (Int) -> Unit,
    onCrearPaseo: () -> Unit
) {
    // Lectura de StateFlow (Incluye 'loading' que debe estar en PaseosClienteViewModel)
    val paseos by viewModel.paseos.collectAsState()
    val error by viewModel.error.collectAsState()
    val loading by viewModel.loading.collectAsState() // <--- REFERENCIA CORREGIDA

    LaunchedEffect(Unit) {
        viewModel.cargarPaseos()
    }

    val paseosActuales = paseos.filter { it.status != "Finalizado" && it.status != "Rechazado" }
    val historialPaseos = paseos.filter { it.status == "Finalizado" || it.status == "Rechazado" }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Mis Paseos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onCrearPaseo) {
                Text("+" , style = MaterialTheme.typography.headlineSmall)
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            if (loading) { // <--- USO CORRECTO DE LA VARIABLE 'loading'
                LinearProgressIndicator(Modifier.fillMaxWidth())
            }

            error?.let { msg ->
                Snackbar { Text("Error: $msg") }
            }

            Text("Paseos Actuales", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(16.dp))

            if (paseosActuales.isEmpty() && !loading) {
                Text("No hay paseos en curso.", modifier = Modifier.padding(horizontal = 16.dp))
            } else {
                LazyRow(contentPadding = PaddingValues(horizontal = 8.dp)) {
                    items(paseosActuales) { paseo ->
                        PaseoCard(paseo = paseo, onClick = { onDetalle(paseo.id) })
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Divider()

            Text("Historial de Paseos", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(16.dp))

            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                if (historialPaseos.isEmpty() && !loading) {
                    item { Text("El historial está vacío.", modifier = Modifier.padding(16.dp)) }
                }
                items(historialPaseos) { paseo ->
                    PaseoCardHistorial(paseo = paseo, onClick = { onDetalle(paseo.id) })
                }
            }
        }
    }
}

// Componentes de tarjetas auxiliares (los dejamos igual)

@Composable
fun PaseoCardHistorial(paseo: com.example.proyectofinalmoviles.data.model.Paseo, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Paseo ID: ${paseo.id}", style = MaterialTheme.typography.titleMedium)
            Text("Estado: ${paseo.status}", style = MaterialTheme.typography.bodyMedium)
            Text("Fecha: ${paseo.scheduled_at}", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun PaseoCard(paseo: com.example.proyectofinalmoviles.data.model.Paseo, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .padding(horizontal = 8.dp)
            .clickable(onClick = onClick)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(paseo.pet?.name ?: "Mascota N/A", style = MaterialTheme.typography.titleMedium)
            Text("Paseador: ${paseo.walker?.name ?: "Asignando"}")
            Text("Estado: ${paseo.status}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}