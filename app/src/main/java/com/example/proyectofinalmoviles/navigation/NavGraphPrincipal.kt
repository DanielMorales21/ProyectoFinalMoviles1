package com.example.proyectofinalmoviles.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
// Asegúrate de que este import exista y apunte a tu ubicación de StartViewModel
import com.example.proyectofinalmoviles.viewmodel.StartViewModel

// --- PANTALLA DE DECISIÓN DE ROL (MOVIDA Y MANTENIDA AQUÍ POR SIMPLICIDAD) ---
@Composable
fun RoleSelectionScreen(
    onNavigateCliente: () -> Unit,
    onNavigatePaseador: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Selecciona tu Rol de Usuario", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(40.dp))

        Button(onClick = onNavigateCliente) {
            Text("Soy Dueño de Mascota")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNavigatePaseador) {
            Text("Soy Paseador")
        }
    }
}
// -----------------------------------------------------------------------------

@Composable
fun NavGraphPrincipal(
    navController: NavHostController,
    // CORRECCIÓN CLAVE: Inyectamos el ViewModel
    viewModel: StartViewModel = viewModel()
) {
    // 1. Leo el estado de navegación de inicio desde el ViewModel
    val startDestinationState = viewModel.startRoute.collectAsState()

    // El NavHost no puede inicializarse si la ruta de inicio aún es "Loading".
    val startRoute = when (val state = startDestinationState.value) {
        is StartViewModel.StartDestination.Loading -> return // Si está cargando, no dibuja nada
        is StartViewModel.StartDestination.NavigateTo -> state.route // Obtiene la ruta final
    }

    // 2. NavHost principal usando la ruta determinada dinámicamente
    NavHost(
        navController = navController,
        startDestination = startRoute // Ahora es una variable y no un parámetro estático
    ) {
        // Rutas que determinan el flujo completo

        composable("splash_role_check") {
            RoleSelectionScreen(
                onNavigateCliente = {
                    navController.navigate("cliente_flow") {
                        popUpTo("splash_role_check") { inclusive = true }
                    }
                },
                onNavigatePaseador = {
                    navController.navigate("paseador_flow") {
                        popUpTo("splash_role_check") { inclusive = true }
                    }
                }
            )
        }

        composable("cliente_flow") {
            // Pasamos el navController para que el subgrafo pueda navegar internamente
            NavGraphCliente(navController)
        }

        composable("paseador_flow") {
            NavGraphPaseador(navController)
        }
    }
}