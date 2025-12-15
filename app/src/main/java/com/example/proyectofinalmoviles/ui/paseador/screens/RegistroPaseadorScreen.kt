package com.example.proyectofinalmoviles.ui.paseador.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.AuthPaseadorViewModel

// Corrección: Añadir la anotación
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroPaseadorScreen(
    onRegisterSuccess: () -> Unit,
    viewModel: AuthPaseadorViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val error by viewModel.error.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Registro Paseador") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Crea tu perfil de Paseador", style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(24.dp))

            OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre Completo") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(password, { password = it }, label = { Text("Contraseña") }, modifier = Modifier.fillMaxWidth())

            Text("Recuerda que debes subir una foto de perfil.", style = MaterialTheme.typography.bodySmall)

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.register(email, nombre, password, foto = null, onSuccess = onRegisterSuccess)
                },
                enabled = !loading && email.isNotBlank() && nombre.isNotBlank() && password.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (loading) {
                    CircularProgressIndicator(Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("REGISTRARSE")
                }
            }

            error?.let { msg ->
                Spacer(Modifier.height(16.dp))
                Text(msg, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}