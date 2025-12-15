package com.example.proyectofinalmoviles.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyectofinalmoviles.ui.paseador.screens.*
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.*

@Composable
fun NavGraphPaseador(navController: NavHostController) {

    val authPaseadorViewModel: AuthPaseadorViewModel = viewModel()
    val paseosPaseadorViewModel: PaseosPaseadorViewModel = viewModel()
    val reviewsPaseadorViewModel: ReviewsPaseadorViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login_paseador"
    ) {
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

        composable("inicio_paseador") {
            InicioPaseadorScreen(
                onPaseos = { navController.navigate("paseos_pendientes") },
                onReviews = { navController.navigate("reviews_paseador") }
            )
        }

        // --- PASEOS ---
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

        // --- REVIEWS ---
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