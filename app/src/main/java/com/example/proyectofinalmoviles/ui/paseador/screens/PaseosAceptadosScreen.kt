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
fun PaseosAceptadosScreen(
    onDetalle: (Int) -> Unit,
    viewModel: PaseosPaseadorViewModel = viewModel()
) {
    val aceptados by viewModel.aceptados.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarAceptados()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Paseos Aceptados") }) }) { padding ->
        if (aceptados.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No tienes paseos aceptados pendientes de inicio.")
            }
        }

        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(aceptados) { paseo ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Paseo ID: ${paseo.id}", style = MaterialTheme.typography.titleMedium)

                        // CORRECCIÓN: Usamos 'scheduled_at' (string completo de fecha y hora)
                        Text("Programado: ${paseo.scheduled_at}", style = MaterialTheme.typography.bodyMedium)

                        // CORRECCIÓN: Usamos 'status' en lugar de 'estado'
                        Text("Estado: ${paseo.status}", style = MaterialTheme.typography.bodySmall)

                        Spacer(Modifier.height(8.dp))

                        Button(
                            onClick = { onDetalle(paseo.id) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Ver detalle y comenzar")
                        }
                    }
                }
            }
        }
    }
}