package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.PaseosClienteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewPaseoScreen(
    paseoId: Int,
    onEnviarSuccess: () -> Unit,
    viewModel: PaseosClienteViewModel = viewModel()
) {
    var rating by remember { mutableStateOf(5) }
    var comentario by remember { mutableStateOf("") }

    // NOTA: Asumimos que PaseosClienteViewModel tiene la función para enviar el review
    val error by viewModel.error.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Calificar Paseo #$paseoId") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Puntuación y Comentario", style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(16.dp))

            Text("Puntuación: $rating / 5", style = MaterialTheme.typography.titleMedium)
            Slider(
                value = rating.toFloat(),
                onValueChange = { rating = it.toInt() },
                valueRange = 1f..5f,
                steps = 3,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = comentario,
                onValueChange = { comentario = it },
                label = { Text("Comentario (Opcional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(Modifier.height(24.dp))

            Button(
                // Llama al ViewModel para crear la review
                onClick = {
                    // El ViewModel ya tiene la función dejarReview(paseoId, rating, comment)
                    viewModel.dejarReview(paseoId, rating, comentario)
                    onEnviarSuccess()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ENVIAR REVIEW")
            }

            error?.let { msg ->
                Spacer(Modifier.height(16.dp))
                Text(msg, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}