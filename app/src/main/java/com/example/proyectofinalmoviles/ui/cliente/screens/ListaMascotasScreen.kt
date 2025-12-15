package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.MascotasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaMascotasScreen(
    viewModel: MascotasViewModel = viewModel(),
    onDetalle: (Int) -> Unit,
    onAgregar: () -> Unit // Añadido para la acción de agregar mascota
) {
    // CORRECCIÓN: Lectura correcta de StateFlow
    val mascotas by viewModel.mascotas.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Cargar datos al entrar
    LaunchedEffect(Unit) {
        viewModel.cargarMascotas()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Mis Mascotas") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAgregar) {
                Text("+", style = MaterialTheme.typography.headlineSmall)
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            if (loading) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
            } else if (mascotas.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("No tienes mascotas registradas.", style = MaterialTheme.typography.titleMedium)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    // CORRECCIÓN: Usamos 'mascotas' del StateFlow
                    items(mascotas) { mascota ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { onDetalle(mascota.id) }
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(mascota.name, style = MaterialTheme.typography.titleMedium)
                                Text("Tipo: ${mascota.type ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                                Text("Notas: ${mascota.notes ?: "Ninguna"}", style = MaterialTheme.typography.bodySmall)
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
}