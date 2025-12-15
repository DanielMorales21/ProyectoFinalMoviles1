package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.ReviewsPaseadorViewModel

// Corrección: Añadir la anotación
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewsPaseadorScreen(
    onDetalle: (Int) -> Unit,
    viewModel: ReviewsPaseadorViewModel = viewModel()
) {
    val reviews by viewModel.reviews.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarReviews()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Mis Reviews") }) }) { padding ->
        if (reviews.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Aún no tienes reviews.")
            }
        }

        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(reviews) { review ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Puntuación: ${review.rating} / 5", style = MaterialTheme.typography.titleLarge)
                        }
                        Spacer(Modifier.height(8.dp))

                        Text("Comentario:", style = MaterialTheme.typography.titleSmall)
                        Text(review.comment, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(8.dp))

                        TextButton(
                            onClick = { onDetalle(review.id) },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Ver Detalle")
                        }
                    }
                }
            }
        }
    }
}