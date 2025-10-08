package com.example.appnotas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appnotas.components.NoteCard
import com.example.appnotas.model.Note


//Esta es nuestra pantalla principal donde se guardan las notas
//Tiene un boton solamente para crear una nota sencilla con su titulo y la descripcion
//Usa el navController para ir ala pantalla de creacion
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, notes: List<Note>) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Notas", "Tareas")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Entradas") },
                actions = {
                    IconButton(onClick = { /* Buscar */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Buscar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("create") }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                items(notes) { note ->
                    NoteCard(title = note.title, description = note.description)
                }
            }
        }
    }
}
