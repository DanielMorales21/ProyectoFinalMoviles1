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
fun InicioPaseadorScreen(
    onPaseos: () -> Unit,
    onReviews: () -> Unit,
    viewModel: PaseosPaseadorViewModel = viewModel()
) {
    var isAvailable by remember { mutableStateOf(false) }

    Scaffold(topBar = { TopAppBar(title = { Text("Dashboard Paseador") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("¡Bienvenido Paseador!", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Disponibilidad de Trabajo", style = MaterialTheme.typography.titleMedium)
                        Text(if (isAvailable) "Activo" else "Inactivo", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = isAvailable,
                        onCheckedChange = {
                            isAvailable = it
                            // Lógica para POST a /walkers/availability
                        }
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            NavigationCardSimple(title = "Mis Paseos", onClick = onPaseos)
            Spacer(Modifier.height(16.dp))
            NavigationCardSimple(title = "Mis Reviews", onClick = onReviews)
        }
    }
}

@Composable
fun NavigationCardSimple(title: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = MaterialTheme.typography.titleMedium)
        }
    }
}