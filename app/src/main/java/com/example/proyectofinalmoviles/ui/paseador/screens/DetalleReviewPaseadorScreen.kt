package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.ReviewsPaseadorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleReviewPaseadorScreen(
    reviewId: Int,
    viewModel: ReviewsPaseadorViewModel = viewModel()
) {
    val reviewDetalle by viewModel.reviewDetalle.collectAsState()

    LaunchedEffect(reviewId) {
        viewModel.cargarReview(reviewId)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Detalle de Review #$reviewId") }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            reviewDetalle?.let { review ->
                Text("Puntuación: ${review.rating} / 5", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(16.dp))

                Text("Comentario del Cliente:", style = MaterialTheme.typography.titleMedium)
                Text(review.comment, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(16.dp))

                // CORRECCIÓN: Se cambia 'paseoId' por 'walkId' (o el nombre real en tu modelo Review)
                Text("ID del Paseo Asociado: ${review.walk_id}", style = MaterialTheme.typography.bodySmall)
            } ?: run {
                LinearProgressIndicator(Modifier.fillMaxWidth())
                Text("Cargando detalle...")
            }
        }
    }
}