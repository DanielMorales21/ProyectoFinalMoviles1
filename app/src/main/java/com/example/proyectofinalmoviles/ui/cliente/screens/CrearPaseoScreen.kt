package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Esta pantalla, según la consigna, necesita seleccionar paseador, mascota, fecha, hora, duración y nota.
// Aquí solo manejaremos la navegación (onCrear) y la nota, simplificando la interfaz.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearPaseoScreen(
    onCrear: (String) -> Unit // Asumimos que esta función es temporal y pronto recibirá más argumentos
) {
    var nota by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Solicitar Nuevo Paseo") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Ingresa los detalles de la solicitud", style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(24.dp))

            // Aquí irían los campos de fecha, hora, duración y selección de mascota
            Text("Selección de Fecha, Hora y Mascota...", style = MaterialTheme.typography.bodySmall)

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = nota,
                onValueChange = { nota = it },
                label = { Text("Nota adicional para el paseador") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5
            )

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { onCrear(nota) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("SOLICITAR PASEO")
            }
        }
    }
}