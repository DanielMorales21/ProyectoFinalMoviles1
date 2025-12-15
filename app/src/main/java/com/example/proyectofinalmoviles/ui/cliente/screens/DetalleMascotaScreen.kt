package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyectofinalmoviles.data.model.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleMascotaScreen(
    mascota: Mascota,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalle de Mascota") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(mascota.name, style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(16.dp))

            // Manejo de nulls con el operador Elvis (?: "")
            Text("Tipo: ${mascota.type ?: "No especificado"}", style = MaterialTheme.typography.bodyLarge)
            Text("Notas: ${mascota.notes ?: "Ninguna nota"}", style = MaterialTheme.typography.bodyLarge)

            // Placeholder de foto
            Spacer(Modifier.height(16.dp))
            HorizontalDivider()
            Text("Foto de perfil: ${mascota.photo_url}", style = MaterialTheme.typography.bodySmall)

            Spacer(Modifier.height(32.dp))

            Button(onClick = onEditar, modifier = Modifier.fillMaxWidth()) {
                Text("EDITAR MASCOTA")
            }

            Spacer(Modifier.height(8.dp))

            // Botón de eliminar más visible (con color de error)
            Button(
                onClick = onEliminar,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("ELIMINAR MASCOTA")
            }
        }
    }
}