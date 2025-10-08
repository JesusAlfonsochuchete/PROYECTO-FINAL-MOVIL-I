package com.example.appnotas.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// En la parte de la nota solo esta agarrando tipo de letra y el tamañp
//Esta es llamado desde donde estamos creando la nota para que se gaurde en el home
@Composable
fun NoteCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = description)
        }
    }
}
