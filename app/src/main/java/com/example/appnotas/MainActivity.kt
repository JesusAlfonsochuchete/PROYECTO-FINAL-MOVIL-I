package com.example.appnotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appnotas.model.Note
import com.example.appnotas.screens.CreateEditScreen
import com.example.appnotas.screens.HomeScreen
import com.example.appnotas.ui.theme.AppNotasTheme


//Jesus Alfonso Martinez Martinez y Cristian Herrera Gonzalez
//Aqui se inicia toda la interfaz de usuari
//Aqui dejamos la appNavigation que esta la usamos para controlar la navegacion entre paginas
//Y el appnotastheme es donde aplicamos los colores y el estilo del tema
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNotasTheme {
                Surface {
                    AppNavigation() //
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val notes = remember { mutableStateListOf<Note>() }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { HomeScreen(navController, notes) }
        composable("create") {
            CreateEditScreen(
                navController = navController,
                onSaveNote = { note ->
                    notes.add(note)
                }
            )
        }
    }
}
