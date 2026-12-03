package com.example.mylearningBase.ui


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
* Función que mostrará na pantalla a parte do resumo, que indicara o progreso académico, mostrando
* a relación de modulos superados fronte ao conxunto de módulos totais, e a porcentaxe de módulos superados
* fronte ao total de módulos.
* */
@Composable
fun Resumo(
    total: Int,
    superados: Int
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Progreso académico",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = " ????  módulos superados",                     //   TODO()           A COMPLETAR PARA AMOSAR A INFORMACIÓN CORRECTA
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Porcentaxe de módulos superados:  ????   %",   //   TODO()           A COMPLETAR PARA AMOSAR A INFORMACIÓN CORRECTA
                style = MaterialTheme.typography.headlineSmall
            )

        }
    }
}