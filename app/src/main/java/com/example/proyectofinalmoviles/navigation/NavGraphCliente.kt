package com.example.proyectofinalmoviles.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyectofinalmoviles.ui.cliente.screens.*
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.*

@Composable
fun NavGraphCliente(navController: NavHostController) {

    // Instanciamos ViewModels (Hilt o Koin es mejor, pero aquí usamos viewModel())
    val authClienteViewModel: AuthClienteViewModel = viewModel()
    val mascotasViewModel: MascotasViewModel = viewModel()
    val paseosClienteViewModel: PaseosClienteViewModel = viewModel()
    val paseadorDetalleViewModel: PaseadorDetalleViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login_cliente"
    ) {
        composable("login_cliente") {
            LoginClienteScreen(
                onLoginSuccess = { navController.navigate("inicio_cliente") },
                onNavigateToRegister = { navController.navigate("registro_cliente") },
                viewModel = authClienteViewModel
            )
        }

        composable("registro_cliente") {
            RegistroClienteScreen(
                onRegisterSuccess = { navController.navigate("login_cliente") },
                viewModel = authClienteViewModel
            )
        }

        composable("inicio_cliente") {
            InicioClienteScreen(
                onMascotas = { navController.navigate("mascotas") },
                onPaseos = { navController.navigate("paseos_cliente") }
            )
        }

        // --- MASCOTAS ---
        composable("mascotas") {
            ListaMascotasScreen(
                viewModel = mascotasViewModel,
                onDetalle = { id -> navController.navigate("detalle_mascota/$id") },
                onAgregar = { navController.navigate("crear_mascota") } // Asumo que se crea una nueva pantalla para crear/editar
            )
        }

        composable(
            route = "detalle_mascota/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0
            // Aquí necesitarías cargar la mascota por ID
            // DetalleMascotaScreen(mascota, onEditar = { ... }, onEliminar = { ... })
        }

        composable(
            route = "editar_mascota/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            // EditarMascotaScreen(mascota, onGuardar = { ... })
        }

        // --- PASEOS ---
        composable("paseos_cliente") {
            ListaPaseosScreen(
                viewModel = paseosClienteViewModel,
                onDetalle = { id -> navController.navigate("detalle_paseo/$id") },
                onCrearPaseo = { navController.navigate("lista_paseadores") }
            )
        }

        composable(
            route = "detalle_paseo/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            // DetallePaseoScreen(paseo, puntos)
        }

        composable("lista_paseadores") {
            ListaPaseadoresScreen(
                viewModel = paseadorDetalleViewModel,
                onDetalle = { id -> navController.navigate("detalle_paseador/$id") }
            )
        }

        composable(
            route = "detalle_paseador/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            // DetallePaseadorScreen(paseador, onSolicitar = { navController.navigate("crear_paseo") })
        }

        composable("crear_paseo") {
            // CrearPaseoScreen
        }

        composable(
            route = "review_paseo/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val paseoId = backStack.arguments?.getInt("id") ?: 0
            ReviewPaseoScreen(
                paseoId = paseoId,
                onEnviarSuccess = { navController.popBackStack() },
                viewModel = paseosClienteViewModel
            )
        }
    }
}