package com.example.myactividadesfisicas.ui.actividade


import androidx.compose.ui.graphics.Color
import java.util.Calendar



data class Actividade(
    val nome: String,
    val tipo: String,
    val duracion: Int,
    val calorias: Int,
    val dataMillis: Long = System.currentTimeMillis()
)

// Tipos de actividades dispoñibles
val tiposActividade = listOf(
    "Correr",
    "Camiñar",
    "Ciclismo",
    "Natación",
    "Musculación"
)

// Cor asociada a cada tipo de actividade
fun obterCor(tipo: String): Color {
    return when (tipo) {
        "Correr" -> Color(0xFF2196F3)
        "Camiñar" -> Color(0xFF4CAF50)
        "Ciclismo" -> Color(0xFFFF9800)
        "Natación" -> Color(0xFF9C27B0)
        "Musculación" -> Color(0xFFF44336)
        else -> Color.Gray
    }
}

// Datos iniciais de exemplo
fun obterActividades(): List<Actividade> {
    return listOf(
        Actividade("Carreira matinal", "Correr", 30, 300),
        Actividade("Paseo", "Camiñar", 45, 150),
        Actividade("Bicicleta", "Ciclismo", 60, 400),
        Actividade("Carreira", "Correr", 20, 200),
        Actividade("Natación", "Natación", 40, 350),
        Actividade("Adestramento", "Musculación", 50, 250)
    )
}

// Cálculos xerais
fun calcularTempoTotal(
    actividades: List<Actividade>
): Int {
    return actividades.sumOf { it.duracion }
}


fun calcularCaloriasTotais(
    actividades: List<Actividade>
): Int {
    return actividades.sumOf { it.calorias }
}

fun obterActividadeMaiorDuracion(
    actividades: List<Actividade>
): Actividade? {
    return actividades.maxByOrNull { it.duracion }
}

fun contarPorTipo(
    actividades: List<Actividade>,
    tipo: String
): Int {
    return actividades.count { it.tipo == tipo }
}

fun calcularPorcentaxe(
    cantidade: Int,
    total: Int
): Float {
    if (total == 0) return 0f

    return cantidade.toFloat() / total * 100
}

// Obter o comezo da semana actual (luns)
fun inicioSemanaActual(): Long {
    val calendario = Calendar.getInstance()

    calendario.firstDayOfWeek = Calendar.MONDAY
    calendario.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)

    calendario.set(Calendar.HOUR_OF_DAY, 0)
    calendario.set(Calendar.MINUTE, 0)
    calendario.set(Calendar.SECOND, 0)
    calendario.set(Calendar.MILLISECOND, 0)

    return calendario.timeInMillis
}

// Filtrar actividades da semana actual
fun obterActividadesSemana(
    actividades: List<Actividade>
): List<Actividade> {

    val inicio = inicioSemanaActual()

    val calendario = Calendar.getInstance()
    calendario.timeInMillis = inicio
    calendario.add(Calendar.DAY_OF_YEAR, 7)

    val fin = calendario.timeInMillis

    return actividades.filter {
        it.dataMillis >= inicio && it.dataMillis < fin
    }
}



