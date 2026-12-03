package com.example.mylearningBase.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mylearningBase.datos.Modulo

/*
* Función que imprimirá a información de cada módulo. Esta información mostrarase nun contenedor con
* unha elevación de 3.dp. Ademáis amosará os elementos necesarios que permitirán actuar co Modulo:
* marcalo como superado e marcalo para poder visualizar as unidades didácticas que compoñen o modulo.
*
* No caso de que o módulo este superado, a cor de fondo do contenedo será diferente: MaterialTheme.colorScheme.tertiaryContainer,
* mentres que a cor por defecto será: MaterialTheme.colorScheme.surface.
*
* O contenedor terá unha elevación de 3.dp.
*
*
* */
@Composable
fun InfoModulo(
    modulo: Modulo,
    onExpandir: () -> Unit,
    onCambiarEstado: () -> Unit
) {

    TODO() // Completar a función para que amose a información do módulo, e permita cambiar o estado de superación e de expansión do módulo.

    // Os estílos dos textos poderán ser:
    // style = MaterialTheme.typography.titleMedium, style = MaterialTheme.typography.bodySmall, style = MaterialTheme.typography.labelMedium

    //E as cores de fondo do contenedor serán:
    //  Sobre o contenedor que lle corresponde aplicará indicar cores de MaterialTheme:
    //   ... que sexa .... containerColor = MaterialTheme.colorScheme.tertiaryContainer ou MaterialTheme.colorScheme.surface

    // A elevación do contenedor será: de 3.dp, e a forma do contenedor será: RoundedCornerShape(16.dp)

    // os iconos que se amosarán serán:
    // Icons.Outlined.ExpandLess, Icons.Outlined.ExpandMore, Icons.Outlined.CheckCircle, Icons.Outlined.RadioButtonUnchecked





}