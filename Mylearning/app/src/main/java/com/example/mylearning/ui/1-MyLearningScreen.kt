package com.example.mylearning.ui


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
import com.example.mylearning.datos.Modulo

@Composable
fun MyLearningScreen(
    modulos: List<Modulo>,
    onCambiarEstado: (Int, List<Modulo>) -> Unit,
    onCambiarExpansion: (Int,List<Modulo>) -> Unit,
    onRestablecer: () -> Unit
) {

    val total = modulos.size

    val superados = modulos.count {
        it.superado
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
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

        Spacer(modifier = Modifier.height(20.dp))

        // Resumo do progreso
        ResumoCard(
            total = total,
            superados = superados
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Módulos",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Lista de módulos
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(
                items = modulos,
            ) { modulo ->

                ModuloCard(
                    modulo = modulo,
                    onExpandir = {
                        onCambiarExpansion(modulo.id, modulos)
                    },
                    onCambiarEstado = {
                        onCambiarEstado(modulo.id, modulos)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botón de restablecemento
        Button(
            onClick = onRestablecer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Restablecer progreso")
        }
    }
}