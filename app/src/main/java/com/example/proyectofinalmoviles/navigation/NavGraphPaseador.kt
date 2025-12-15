package com.example.proyectofinalmoviles.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyectofinalmoviles.data.di.AppContainer // NUEVO IMPORT
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.AuthPaseadorViewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.PaseosPaseadorViewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.ReviewsPaseadorViewModel
import com.example.proyectofinalmoviles.ui.paseador.screens.*
import com.example.proyectofinalmoviles.viewmodel.AuthViewModelFactory
import com.example.proyectofinalmoviles.viewmodel.PaseosViewModelFactory
import com.example.proyectofinalmoviles.viewmodel.ReviewsViewModelFactory


@Composable
fun NavGraphPaseador(navController: NavHostController, container: AppContainer) { // <-- ¡RECIBE EL CONTENEDOR!

    val authFactory = AuthViewModelFactory(container.authRepository)
    val paseosFactory = PaseosViewModelFactory(container.paseosRepository)
    val reviewsFactory = ReviewsViewModelFactory(container.reviewsRepository)

    val authPaseadorViewModel: AuthPaseadorViewModel = viewModel(factory = authFactory)
    val paseosPaseadorViewModel: PaseosPaseadorViewModel = viewModel(factory = paseosFactory)
    val reviewsPaseadorViewModel: ReviewsPaseadorViewModel = viewModel(factory = reviewsFactory)

    NavHost(
        navController = navController,
        startDestination = "login_paseador"
    ) {
        // RUTA DE AUTENTICACIÓN
        composable("login_paseador") {
            LoginPaseadorScreen(
                onLoginSuccess = { navController.navigate("inicio_paseador") },
                onNavigateToRegister = { navController.navigate("registro_paseador") },
                viewModel = authPaseadorViewModel
            )
        }

        composable("registro_paseador") {
            RegistroPaseadorScreen(
                onRegisterSuccess = { navController.navigate("login_paseador") },
                viewModel = authPaseadorViewModel
            )
        }

        // RUTA DE INICIO
        composable("inicio_paseador") {
            InicioPaseadorScreen(
                onPaseos = { navController.navigate("paseos_pendientes") },
                onReviews = { navController.navigate("reviews_paseador") }
            )
        }

        // --- FLUJO DE PASEOS ---
        composable("paseos_pendientes") {
            PaseosPendientesScreen(viewModel = paseosPaseadorViewModel)
        }

        composable("paseos_aceptados") {
            PaseosAceptadosScreen(
                onDetalle = { id -> navController.navigate("detalle_paseo_paseador/$id") },
                viewModel = paseosPaseadorViewModel
            )
        }

        composable(
            route = "detalle_paseo_paseador/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val paseoId = backStack.arguments?.getInt("id") ?: 0
            DetallePaseoPaseadorScreen(
                paseoId = paseoId,
                onIniciar = { navController.navigate("paseo_en_curso/$paseoId") }
            )
        }

        composable(
            route = "paseo_en_curso/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val paseoId = backStack.arguments?.getInt("id") ?: 0
            PaseoEnCursoScreen(
                paseoId = paseoId,
                viewModel = paseosPaseadorViewModel
            )
        }

        // --- FLUJO DE REVIEWS ---
        composable("reviews_paseador") {
            ReviewsPaseadorScreen(
                onDetalle = { id -> navController.navigate("detalle_review/$id") },
                viewModel = reviewsPaseadorViewModel
            )
        }

        composable(
            route = "detalle_review/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val reviewId = backStack.arguments?.getInt("id") ?: 0
            DetalleReviewPaseadorScreen(
                reviewId = reviewId,
                viewModel = reviewsPaseadorViewModel
            )
        }
    }
}