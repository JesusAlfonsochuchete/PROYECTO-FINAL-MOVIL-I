package com.example.appnotas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appnotas.model.Note

//Aqui el usuario puede escribir una nota despues de haber dado al boton de la pantalla principal
// Al guardar puede volver al home con el navController.popBackStack()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEditScreen(
    navController: NavHostController,
    onSaveNote: (Note) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Nueva Nota") })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (title.isNotBlank() && description.isNotBlank()) {
                        onSaveNote(Note(title, description))
                        navController.popBackStack() // Regresa al Home
                    }
                }
            ) {
                Text("💾")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
