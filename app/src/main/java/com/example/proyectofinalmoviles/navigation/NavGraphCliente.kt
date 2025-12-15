package com.example.proyectofinalmoviles.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyectofinalmoviles.data.di.AppContainer // NECESARIO
import com.example.proyectofinalmoviles.ui.cliente.screens.*
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.*

// --- IMPORTS DE FÁBRICAS CORREGIDOS A TU PAQUETE REAL ---
import com.example.proyectofinalmoviles.viewmodel.AuthViewModelFactory // CORREGIDO
import com.example.proyectofinalmoviles.viewmodel.MascotasViewModelFactory // CORREGIDO
import com.example.proyectofinalmoviles.viewmodel.PaseadorDetalleViewModelFactory // CORREGIDO
import com.example.proyectofinalmoviles.viewmodel.PaseosViewModelFactory // CORREGIDO


@Composable
fun NavGraphCliente(navController: NavHostController, container: AppContainer) { // <-- ¡RECIBE EL CONTENEDOR!

    // 1. DEFINICIÓN DE FÁBRICAS USANDO EL AppContainer
    val authFactory = AuthViewModelFactory(container.authRepository)
    val mascotasFactory = MascotasViewModelFactory(container.mascotasRepository)
    val paseosFactory = PaseosViewModelFactory(container.paseosRepository)
    val paseadorDetalleFactory = PaseadorDetalleViewModelFactory(container.paseadorRepository)

    // 2. INSTANCIACIÓN DE VIEWMODELS USANDO LAS FÁBRICAS (SOLUCIÓN AL CRASHEO)
    // ESTO EVITA EL ERROR NoSuchMethodException
    val authClienteViewModel: AuthClienteViewModel = viewModel(factory = authFactory)
    val mascotasViewModel: MascotasViewModel = viewModel(factory = mascotasFactory)
    val paseosClienteViewModel: PaseosClienteViewModel = viewModel(factory = paseosFactory)
    val paseadorDetalleViewModel: PaseadorDetalleViewModel = viewModel(factory = paseadorDetalleFactory)

    NavHost(
        navController = navController,
        startDestination = "login_cliente"
    ) {
        // --- AUTENTICACIÓN ---
        composable("login_cliente") {
            LoginClienteScreen(
                onLoginSuccess = { navController.navigate("inicio_cliente") },
                onNavigateToRegister = { navController.navigate("registro_cliente") },
                viewModel = authClienteViewModel // Usa la instancia inyectada
            )
        }

        composable("registro_cliente") {
            RegistroClienteScreen(onRegisterSuccess = { navController.navigate("login_cliente") })
        }

        // --- INICIO ---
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
                onAgregar = { navController.navigate("crear_mascota") }
            )
        }

        composable(
            route = "detalle_mascota/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0

            LaunchedEffect(id) {
                mascotasViewModel.cargarMascotas()
            }
            val mascota = mascotasViewModel.mascotas.collectAsState().value.find { it.id == id }

            mascota?.let {
                DetalleMascotaScreen(
                    mascota = it,
                    onEditar = { navController.navigate("editar_mascota/$id") },
                    onEliminar = {
                        mascotasViewModel.eliminarMascota(id)
                        navController.popBackStack("mascotas", false)
                    }
                )
            } ?: Text("Cargando detalle...")
        }

        composable(
            route = "editar_mascota/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            Text("Pantalla Editar Mascota")
        }

        composable("crear_mascota") {
            Text("Pantalla Crear Mascota")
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
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0
            val paseo = paseosClienteViewModel.paseos.collectAsState().value.find { it.id == id } // CORRECCIÓN LÓGICA

            paseo?.let {
                Text("Detalle Paseo ID: ${it.id}")
            } ?: Text("Cargando detalle de paseo...")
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
            Text("Detalle Paseador")
        }

        composable("crear_paseo") {
            Text("Pantalla Crear Paseo")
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