package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.maps.android.compose.*
import com.google.android.gms.maps.model.LatLng
import com.example.proyectofinalmoviles.data.model.Paseo
import com.google.android.gms.maps.model.CameraPosition

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePaseoScreen(
    paseo: Paseo,
    puntos: List<LatLng>, // Puntos del recorrido (solo si el paseo está "En curso" o "Finalizado")
    onReview: () -> Unit // Añadido para la consigna: calificar paseo finalizado
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalle de Paseo #${paseo.id}") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {

            // Mapa visible solo si hay puntos o si el estado es relevante para el monitoreo
            if (paseo.status == "En curso" || paseo.status == "Finalizado") {
                GoogleMap(
                    modifier = Modifier.weight(1f),
                    cameraPositionState = rememberCameraPositionState {
                        position = CameraPosition.fromLatLngZoom(
                            puntos.firstOrNull() ?: LatLng(0.0, 0.0),
                            15f
                        )
                    }
                ) {
                    if (puntos.isNotEmpty()) {
                        Polyline(points = puntos)
                        // Marker(position = puntos.last()) // Opcional: marcador del paseador
                    }
                }
            } else {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Mapa disponible cuando el paseo esté en curso.", style = MaterialTheme.typography.bodyMedium)
                }
            }


            Column(Modifier.padding(16.dp)) {
                Text("Mascota: ${paseo.pet?.name ?: "N/A"}", style = MaterialTheme.typography.titleMedium)

                // CORRECCIÓN: Usamos 'status' y 'scheduled_at'
                Text("Estado: ${paseo.status ?: "Desconocido"}", style = MaterialTheme.typography.bodyLarge)
                Text("Programado: ${paseo.scheduled_at ?: "N/D"}", style = MaterialTheme.typography.bodyLarge)

                Spacer(Modifier.height(16.dp))

                // Botón de Review si el paseo está finalizado (según consigna)
                if (paseo.status == "Finalizado") {
                    Button(onClick = onReview, modifier = Modifier.fillMaxWidth()) {
                        Text("DEJAR CALIFICACIÓN Y COMENTARIO")
                    }
                }
            }
        }
    }
}