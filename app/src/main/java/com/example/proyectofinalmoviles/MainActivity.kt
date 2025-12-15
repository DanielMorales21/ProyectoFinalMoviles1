package com.example.proyectofinalmoviles

import StartViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

// IMPORTS NECESARIOS
import com.example.proyectofinalmoviles.data.di.AppContainer
import com.example.proyectofinalmoviles.data.di.DefaultAppContainer
import com.example.proyectofinalmoviles.data.storage.TokenManager
import com.example.proyectofinalmoviles.navigation.NavGraphPrincipal
import com.example.proyectofinalmoviles.ui.theme.ProyectoFinalMovilesTheme
import com.example.proyectofinalmoviles.viewmodel.StartViewModel

class MainActivity : ComponentActivity() {

    private lateinit var container: AppContainer
    private lateinit var tokenManager: TokenManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        tokenManager = TokenManager(applicationContext)
        container = DefaultAppContainer(tokenManager)

        // 2. CREACIÓN DE LA FÁBRICA DE START VIEWMODEL
        val startViewModelFactory = StartViewModelFactory(applicationContext)

        setContent {
            ProyectoFinalMovilesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    val startViewModel: StartViewModel = viewModel(
                        modelClass = StartViewModel::class.java, // Especificamos la clase
                        factory = startViewModelFactory
                    )

                    NavGraphPrincipal(
                        navController = navController,
                        appContainer = container, // Pasamos el AppContainer
                        viewModel = startViewModel
                    )
                }
            }
        }
    }
}