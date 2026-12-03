package com.example.myactividadesfisicas


import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myactividadesfisicas.ui.actividade.Actividade
import com.example.myactividadesfisicas.ui.actividade.tiposActividade
import com.example.myactividadesfisicas.ui.actividade.obterCor
import com.example.myactividadesfisicas.ui.actividade.contarPorTipo
import com.example.myactividadesfisicas.ui.actividade.calcularPorcentaxe
import com.example.myactividadesfisicas.ui.actividade.calcularCaloriasTotais
import com.example.myactividadesfisicas.ui.actividade.calcularTempoTotal
import com.example.myactividadesfisicas.ui.actividade.obterActividadeMaiorDuracion
import com.example.myactividadesfisicas.ui.actividade.obterActividades
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.intl.Locale
import java.util.Locale
import com.example.myactividadesfisicas.ui.actividade.obterActividadesSemana


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                FitTrackApp()
            }
        }
    }
}

// As tres pantallas da aplicación
enum class Pantalla {
    REXISTRO,
    ESTATISTICAS,
    OBXECTIVOS
}



@Composable
fun FitTrackApp() {

    val actividades = remember {
        mutableStateListOf<Actividade>().apply {
            addAll(obterActividades())
        }
    }

    var pantallaSeleccionada by rememberSaveable{
        mutableStateOf(Pantalla.REXISTRO)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = pantallaSeleccionada == Pantalla.REXISTRO,
                    onClick = {
                        pantallaSeleccionada = Pantalla.REXISTRO
                    },
                    icon = {},
                    label = { Text("Rexistro") }
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == Pantalla.ESTATISTICAS,
                    onClick = {
                        pantallaSeleccionada = Pantalla.ESTATISTICAS
                    },
                    icon = {},
                    label = { Text("Estatísticas") }
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == Pantalla.OBXECTIVOS,
                    onClick = {
                        pantallaSeleccionada = Pantalla.OBXECTIVOS
                    },
                    icon = {},
                    label = { Text("Obxectivos") }
                )
            }
        }
    ) { padding ->

        when (pantallaSeleccionada) {

            Pantalla.REXISTRO -> {
                PantallaRexistro(
                    actividades = actividades,
                    modifier = Modifier.padding(padding)
                )
            }

            Pantalla.ESTATISTICAS -> {
                PantallaEstatisticas(
                    actividades = actividades,
                    modifier = Modifier.padding(padding),
                )
            }

            Pantalla.OBXECTIVOS -> {
                PantallaObxectivos(
                    actividades = actividades,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

// --------------------------------------------------
// PANTALLA 1: REXISTRO DE ACTIVIDADES
// --------------------------------------------------


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRexistro(
    actividades: SnapshotStateList<Actividade>,
    modifier: Modifier = Modifier
) {

    var nome by rememberSaveable { mutableStateOf("") }
    var tipoSeleccionado by rememberSaveable { mutableStateOf("") }
    var duracion by rememberSaveable { mutableStateOf("") }
    var calorias by rememberSaveable { mutableStateOf("") }

    var expanded by rememberSaveable { mutableStateOf(false) }
    var erro by rememberSaveable { mutableStateOf("") }

    val azulFit = Color(0xFF1565C0)
    val fondo = Color(0xFFF3F6FC)


    /*TODO*/
}





// --------------------------------------------------
// PANTALLA 2: ESTATÍSTICAS
// --------------------------------------------------


@Composable
fun PantallaEstatisticas(
    actividades: List<Actividade>,
    modifier: Modifier = Modifier
) {

    val totalTempo = calcularTempoTotal(actividades)
    val totalCalorias = calcularCaloriasTotais(actividades)
    val actividadeMaior = obterActividadeMaiorDuracion(actividades)

    val azulFit = Color(0xFF1565C0)
    val fondo = Color(0xFFF3F6FC)


    /*TODO*/

}



// Gráfico de sectores tipo donut mediante Canvas
@Composable
fun GraficoCircular(
    actividades: List<Actividade>
) {

    val total = actividades.size

/*TODO*/

}


// --------------------------------------------------
// PANTALLA 3: OBXECTIVOS SEMANAIS
// --------------------------------------------------

@Composable
fun PantallaObxectivos(
    actividades: List<Actividade>,
    modifier: Modifier = Modifier
) {

    // Só contamos as actividades da semana actual
    val actividadesSemana = obterActividadesSemana(actividades)

    // Metas semanais
    val metaTipos = 5
    val metaTempo = 300
    val metaCalorias = 2000
    val metaActividades = 7

    // Valores reais
    val tiposRealizados = actividadesSemana
        .map { it.tipo }
        .distinct()
        .size

    val tempoTotal = calcularTempoTotal(actividadesSemana)

    val caloriasTotais = calcularCaloriasTotais(actividadesSemana)

    val numeroActividades = actividadesSemana.size

    /*TODO*/


}

// Compoñente reutilizable para os catro obxectivos
@Composable
fun IndicadorObxectivo(
    titulo: String,
    actual: Int,
    obxectivo: Int,
    unidade: String
) {

    val progreso = if (obxectivo > 0) {
        (actual.toFloat() / obxectivo)
            .coerceIn(0f, 1f)
    } else {
        0f
    }

       /*TODO*/

        if (actual >= obxectivo) {

            Text(
                text = "Obxectivo conseguido!",
                color = Color(0xFF4CAF50),
                style = MaterialTheme.typography.labelSmall
            )
        }
    }






