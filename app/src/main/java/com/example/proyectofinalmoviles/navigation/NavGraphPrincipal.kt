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
import com.example.proyectofinalmoviles.data.di.AppContainer
import com.example.proyectofinalmoviles.viewmodel.StartViewModel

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


@Composable
fun NavGraphPrincipal(
    navController: NavHostController,
    appContainer: AppContainer,
    viewModel: StartViewModel
) {
    // 1. Leo el estado de navegación de inicio desde el ViewModel
    val startDestinationState = viewModel.startRoute.collectAsState()

    val startRoute = when (val state = startDestinationState.value) {
        is StartViewModel.StartDestination.Loading -> return
        is StartViewModel.StartDestination.NavigateTo -> state.route
    }

    // 2. NavHost principal usando la ruta determinada dinámicamente
    NavHost(
        navController = navController,
        startDestination = startRoute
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
            NavGraphCliente(navController, appContainer)
        }

        composable("paseador_flow") {
            NavGraphPaseador(navController, appContainer)
        }
    }
}