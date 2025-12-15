package com.example.proyectofinalmoviles.ui.cliente.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyectofinalmoviles.data.model.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarMascotaScreen(
    mascota: Mascota,
    onGuardar: (String, String, String) -> Unit // onGuardar aún no maneja la foto
) {
    // Manejo de nulls para inicializar los TextField
    var nombre by remember { mutableStateOf(mascota.name) }
    var tipo by remember { mutableStateOf(mascota.type ?: "") }
    var notas by remember { mutableStateOf(mascota.notes ?: "") }

    Scaffold(topBar = { TopAppBar(title = { Text("Editar Mascota: ${mascota.name}") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
        ) {
            Text("Modificar información de la mascota", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(24.dp))

            OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(tipo, { tipo = it }, label = { Text("Tipo") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas (Ej: Alérgico, agresivo)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { onGuardar(nombre, tipo, notas) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("GUARDAR CAMBIOS")
            }
        }
    }
}