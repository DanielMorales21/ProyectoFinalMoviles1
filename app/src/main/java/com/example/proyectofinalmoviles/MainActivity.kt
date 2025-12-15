package com.example.proyectofinalmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.proyectofinalmoviles.navigation.NavGraphPrincipal
import com.example.proyectofinalmoviles.ui.theme.ProyectoFinalMovilesTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalMovilesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // El controlador de navegación que pasaremos a todo el NavGraph
                    val navController = rememberNavController()

                    // Iniciamos el grafo principal.
                    // CORRECCIÓN: Eliminamos el argumento 'startDestination',
                    // ya que NavGraphPrincipal lo obtiene del StartViewModel.
                    NavGraphPrincipal(
                        navController = navController
                    )
                }
            }
        }
    }
}