package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyectofinalmoviles.data.model.Paseador

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePaseadorScreen(
    paseador: Paseador,
    onSolicitar: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalle de Paseador") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(paseador.name, style = MaterialTheme.typography.headlineMedium)
            Text(paseador.email, style = MaterialTheme.typography.bodyMedium)

            Spacer(Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))

            // Muestra Calificación
            Text("Calificación promedio: ${paseador.rating ?: "Sin calificación"}", style = MaterialTheme.typography.titleMedium)

            // CORRECCIÓN: Usamos 'price_hour' del modelo
            Text("Costo por hora: ${paseador.price_hour ?: "N/D"}", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = onSolicitar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("SOLICITAR PASEO CON ESTE PASEADOR")
            }
        }
    }
}