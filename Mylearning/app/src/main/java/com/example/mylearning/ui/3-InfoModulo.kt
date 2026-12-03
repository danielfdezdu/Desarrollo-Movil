package com.example.mylearning.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mylearning.datos.Modulo

@Composable
fun ModuloCard(
    modulo: Modulo,
    onExpandir: () -> Unit,
    onCambiarEstado: () -> Unit
) {

    val corFondo = if (modulo.superado) {
        MaterialTheme.colorScheme.tertiaryContainer
    } else {
        MaterialTheme.colorScheme.surface
    }

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = corFondo
            /*

            OU BEN:

            containerColor = if (modulo.superado) {
                MaterialTheme.colorScheme.tertiaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }

            */
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            // Cabeceira da tarxeta
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = modulo.nome,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "${modulo.codigo} · " +
                                "${modulo.unidades.size} unidades",

                        style = MaterialTheme.typography.bodySmall
                    )
                }

                // Botón de expansión
                IconButton(
                    onClick = onExpandir
                ) {

                    Icon(
                        imageVector = if (modulo.expandido) {
                            Icons.Outlined.ExpandLess
                        } else {
                            Icons.Outlined.ExpandMore
                        },

                        contentDescription = "Expandir ou contraer"
                    )
                }

                // Botón de superación
                IconButton(
                    onClick = onCambiarEstado
                ) {
                    Icon(
                        imageVector = if (modulo.superado) {
                            Icons.Outlined.CheckCircle
                        } else {
                            Icons.Outlined.RadioButtonUnchecked
                        },

                        contentDescription = if (modulo.superado) {
                            "Marcar como non superado"
                        } else {
                            "Marcar como superado"
                        },

                        tint = if (modulo.superado) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }

            // Unidades didácticas
            if (modulo.expandido) {

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                Text(
                    text = "UNIDADES DIDÁCTICAS",
                    style = MaterialTheme.typography.labelMedium
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                modulo.unidades.forEach { unidade ->
                    UnidadeItem(
                        nome = unidade
                    )
                }

            /*  O que non se podería facer, sería anidar elementos LazyColumn, xa que non se permite anidar elementos de scroll dentro doutros elementos de scroll.
                Por iso, a lista de unidades didácticas, terá que ser un forEach, e non un LazyColumn.
            */
            /*     LazyColumn(){
                    items(items = modulo.unidades) { unidade ->
                        UnidadeItem(
                            nome = unidade
                        )
                    }
                }
            */

            }
        }
    }
}