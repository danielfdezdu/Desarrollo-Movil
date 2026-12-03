package com.example.mylearningBase.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mylearningBase.datos.Modulo

@Composable
fun MyLearningScreen(
    modulos: List<Modulo>,
    onCambiarEstado: (Int, List<Modulo>) -> Unit,
    onCambiarExpansion: (Int, List<Modulo>) -> Unit,
    onRestablecer: () -> Unit
) {

    Column(
    ) {
        // Cabeceira
        Text(
            text = "My Learning",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Os meus módulos de 2º DAM",
            style = MaterialTheme.typography.bodyMedium
        )

        TODO() // Completar a función para que amose:

        // RESUMO do progreso académico, amosando a relación de módulos superados fronte ao total de módulos, e a porcentaxe de módulos superados fronte ao total de módulos.
        Text(
            text = "Módulos",
            style = MaterialTheme.typography.titleLarge
        )
        // LISTA DE MODULOS, amosando a información de cada módulo, e permitindo cambiar o estado de superación e de expansión do módulo.

        // BOTÓN que permitirá restablecer a lista de módulos ao seu estado inicial.


    }


}