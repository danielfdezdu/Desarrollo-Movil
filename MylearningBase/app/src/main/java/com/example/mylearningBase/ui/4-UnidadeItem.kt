package com.example.mylearningBase.ui


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
* Función Composable que permitirá mostrar na pantalla o texto recibido como parámetro co Icono de libro:
*       Icons.AutoMirrored.Outlined.MenuBook,
*
* Isto so se mostrará cando esté despregado o módulo.
*
*   Función que aportará 1 Punto.
*
* */
@Composable
fun UnidadeItem(
    nome: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.AutoMirrored.Outlined.MenuBook,
            contentDescription = null,

            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.width(10.dp)
        )

        Text(
            text = nome,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}