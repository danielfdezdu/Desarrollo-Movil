package com.example.xestorgastospersoais

import android.R.attr.enabled
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.xestorgastospersoais.ui.theme.XestorGastosPersoaisTheme
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            XestorGastosPersoaisTheme {


                PantallaGastos()


            }
        }
    }
}



// Modelo que representa un gasto
data class Gasto(
    val categoria: String,
    val importe: Double,
    val cor: Color
)

// Categorías dispoñibles
val categorias = listOf(
    "Alimentación",
    "Transporte",
    "Ocio",
    "Vivenda",
    "Outros",
    "Deportes"
)

// Cores das categorías
val cores = listOf(
    Color(0xFF2196F3),
    Color(0xFFFF9800),
    Color(0xFF4CAF50),
    Color(0xFF9C27B0),
    Color(0xFFF44336)
)

// Datos iniciais
fun obterGastos(): List<Gasto> {

    return listOf(
        Gasto("Alimentación", 300.0, cores[0]),
        Gasto("Transporte", 150.0, cores[1]),
        Gasto("Ocio", 200.0, cores[2]),
        Gasto("Vivenda", 500.0, cores[3]),
        Gasto("Outros", 100.0, cores[4])
    )
}

// Cálculos Kotlin
fun calcularTotal(gastos: List<Gasto>): Double {
    return gastos.sumOf { it.importe }
}

fun calcularPorcentaxe(
    importe: Double,
    total: Double
): Double {

    if (total <= 0) return 0.0

    return importe / total * 100
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaGastos() {

    // Lista observable de gastos
    val gastos = remember {
        mutableStateListOf<Gasto>().apply {
            addAll(obterGastos())
        }
    }

    var categoriaSeleccionada by remember {
        mutableStateOf(categorias[0])
    }

    var importeTexto by remember {
        mutableStateOf("")
    }

    var erro by remember {
        mutableStateOf("")
    }

    val total = calcularTotal(gastos)
    val presuposto = 2000.0
    val totalPresuposto = gastos.sumOf { it.importe }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Xestor de gastos",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Formulario para engadir gastos
        OutlinedTextField(
            value = importeTexto,
            onValueChange = { importeTexto = it },
            label = { Text("Importe do gasto (€)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Selector de categoría
        var expandido by remember {
            mutableStateOf(false)
        }




// Contenedor principal do menú despregable
        ExposedDropdownMenuBox(
            expanded = expandido, // Estado do menú despregable
            onExpandedChange = { expandido = !expandido } // Cambia o estado cando se fai clic no campo de texto
        ) {

            OutlinedTextField(
                value = categoriaSeleccionada,
                onValueChange = {}, // O campo de texto non é editable, só mostra a categoría seleccionada polo que non se fai nada cando se cambia o valor
                readOnly = true,
                label = { Text("Categoría") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon( // Icono que indica se o menú está despregado ou non
                        expanded = expandido
                    )
                },
                modifier = Modifier.menuAnchor( // Ancla o menú despregable ao campo de texto non editable
                    type = ExposedDropdownMenuAnchorType.PrimaryNotEditable, // O campo de texto non editable é o ancla principal do menú despregable
                    enabled = true // O campo de texto non editable está habilitado para que se poida facer clic nel e despregar o menú
                )
            )

            ExposedDropdownMenu( // Menú despregable que mostra as categorías dispoñibles
                expanded = expandido, // Estado do menú despregable
                onDismissRequest = { expandido = false } // Cambia o estado cando se fai clic fóra do menú despregable
            ) {

                categorias.forEach { categoria -> // Itera sobre a lista de categorías dispoñibles

                    DropdownMenuItem( // Para cada categoría, crea un elemento do menú despregable
                        text = { Text(categoria) }, // Mostra o nome da categoría no elemento do menú despregable
                        onClick = { // Cando se fai clic nun elemento do menú despregable, cambia a categoría seleccionada e pecha o menú despregable
                            categoriaSeleccionada = categoria
                            expandido = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = {

                val importe = importeTexto
                    .replace(',', '.')
                    .toDoubleOrNull()

                if (importe == null || importe <= 0) {

                    erro = "Introduce un importe válido"

                } else {

                    val indice = categorias.indexOf(
                        categoriaSeleccionada
                    )

                    gastos.add(
                        Gasto(
                            categoria = categoriaSeleccionada,
                            importe = importe,
                            cor = cores[indice]
                        )
                    )

                    importeTexto = ""
                    erro = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Engadir gasto")
        }

        if (erro.isNotEmpty()) {
            Text(
                text = erro,
                color = Color.Red
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Distribución dos gastos",
            fontSize = 20.sp
        )

/// *****************************************************************
Row(
    horizontalArrangement = Arrangement.SpaceAround
) {
        // Gráfico circular do presuposto
        Box(
            modifier = Modifier.size(150.dp),
            contentAlignment = Alignment.Center
        ) {
            if (presuposto > 0) {

                val progreso = (totalPresuposto / presuposto)
                    .toFloat()
                    .coerceIn(0f, 1f) // Calcula o progreso do círculo como a proporción do gasto total sobre o presuposto, asegurándose de que o valor estea entre 0 e 1

                CircularProgressIndicator( // Componente de progreso circular
                    progress = { progreso },  // Progreso do círculo, que é a proporción do gasto total sobre o presuposto
                    modifier = Modifier.fillMaxSize(),
                    strokeWidth = 20.dp,
                    color = if (totalPresuposto > presuposto) { // Cambia a cor do círculo a vermello se o gasto total supera o presuposto
                        Color.Red
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                    trackColor = MaterialTheme.colorScheme.surfaceVariant // Cor do fondo do círculo, que é a cor de superficie variante do tema actual
                )

                Column( // Contedor vertical para mostrar o gasto total e o progreso do presuposto
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Presuposto total")

                    Text(
                        text = String.format(
                            Locale.getDefault(), // Formato de saída do texto, que é o valor do presuposto con 2 decimais e o símbolo de euro
                            "%.2f €",  //o Formato de saída do texto será: %= Valor, .2 = 2 decimais, f = float, € = símbolo de euro
                            presuposto
                        ),
                        fontSize = 22.sp
                    )

                    Text(
                        text = "${(progreso * 100).toInt()}% do presuposto",
                        fontSize = 12.sp
                    )
                }

            } else {
                Text("Presuposto non válido")
            }
        }


/// *****************************************************************

        Spacer(modifier = Modifier.width(20.dp))

 ///*       // Gráfico Pie Chart
        Box(
            modifier = Modifier.size(150.dp),
            contentAlignment = Alignment.Center
        ) {

            if (total > 0) {

                Canvas(                                    // Compoñente  para debuxar o gráfico circular
                    modifier = Modifier.fillMaxSize()
                ) {

                    var anguloInicial = -90f               // Comeza a debuxar desde a parte superior do círculo

                    val grosor = 20.dp.toPx()              // Calcula o grosor do círculo en píxeles
                    val desprazamento = grosor / 2         // Calcula o desprazamento para que o círculo non se corte polos bordes

                    gastos.forEach { gasto ->              // Itera sobre a lista de gastos para debuxar cada segmento do gráfico circular

                        val angulo = (                     // Calcula o ángulo do segmento do gráfico circular como a proporción do gasto
                                gasto.importe / total * 360 //sobre o total multiplicada por 360 grados
                                ).toFloat()

                        drawArc(                            // Debuxa un arco para representar o segmento do gráfico circular
                            color = gasto.cor,
                            startAngle = anguloInicial,
                            sweepAngle = angulo,
                            useCenter = false,              // Non conecta o arco co centro do círculo, creando un anel en lugar dun sector
                            topLeft = androidx.compose.ui.geometry.Offset( // Calcula a posición superior esquerda do rectángulo que contén o arco,
                                desprazamento,                             // desprazando o arco cara ao centro para que non se corte polos bordes
                                desprazamento
                            ),
                            size = androidx.compose.ui.geometry.Size(      // Calcula o tamaño do rectángulo que contén o arco,
                                size.width - grosor,                       // restando o grosor do círculo para que non se corte polos bordes
                                size.height - grosor
                            ),
                            style = Stroke(                                // Estilo do arco, que é un trazo en lugar de un recheo
                                width = grosor
                            )
                        )

                        anguloInicial += angulo                           // Actualiza o ángulo inicial para o seguinte segmento do gráfico circular,
                    }                                                     // sumando o ángulo do segmento actual ao ángulo inicial
                }

                Column(                                                   // Contedor vertical para mostrar o gasto total
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text("Gasto total")

                    Text(
                        text = String.format(
                            Locale.getDefault(),
                            "%.2f €",
                            total
                        ),
                        fontSize = 22.sp
                    )
                }

            } else {

                Text("Sen gastos rexistrados")
            }
        }

        //*/

}

/// *****************************************************************

        HorizontalDivider()

        Text(
            text = "Detalle por categorías",
            fontSize = 20.sp
        )

        // Lenda e listado de gastos
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            itemsIndexed(gastos) { indice, gasto ->

                val porcentaxe = calcularPorcentaxe(
                    gasto.importe,
                    total
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {


                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Cor da categoría
                        Surface(
                            modifier = Modifier.size(16.dp),
                            shape = CircleShape,
                            color = gasto.cor
                        ) {}

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(gasto.categoria)

                            Text(
                                text = String.format(
                                    Locale.getDefault(),
                                    "%.1f%%",
                                    porcentaxe
                                ),
                                fontSize = 12.sp
                            )
                        }

                        Text(
                            text = String.format(
                                Locale.getDefault(),
                                "%.2f €",
                                gasto.importe
                            )
                        )

                        TextButton(
                            onClick = {
                                gastos.removeAt(indice)
                            }
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    XestorGastosPersoaisTheme {
        Greeting("Android")
    }
}