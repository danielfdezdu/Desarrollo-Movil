package com.example.mylearning.datos

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList


data class Modulo(
    val id: Int,
    val nome: String,
    val codigo: String,
    val unidades: List<String>,
    val superado: Boolean = false,
    val expandido: Boolean = false
)



fun listaModulosInicial(): List<Modulo> {

    return listOf(

        Modulo(
            id = 1,
            nome = "Programación",
            codigo = "PROG",
            unidades = listOf(
                "UD1. Introdución a Kotlin",
                "UD2. Programación orientada a obxectos",
                "UD3. Interfaces con Jetpack Compose",
                "UD4. Navegación e estados",
                "UD5. Persistencia de datos",
                "UD6. Aplicacións multiplataforma"
            ),
            superado = true
        ),

        Modulo(
            id = 2,
            nome = "Programación de dispositivos móbiles",
            codigo = "PDM",
            unidades = listOf(
                "UD1. Introdución a Kotlin",
                "UD2. Programación orientada a obxectos",
                "UD3. Interfaces con Jetpack Compose",
                "UD4. Navegación e estados",
                "UD5. Persistencia de datos",
                "UD6. Aplicacións multiplataforma"
            )
        ),

        Modulo(
            id = 3,
            nome = "Acceso a datos",
            codigo = "AD",
            unidades = listOf(
                "UD1. Introdución a bases de datos",
                "UD2. Consultas SQL",
                "UD3. ORM con Room",
                "UD4. Integración con APIs",
                "UD5. Xestión de datos"
            )
        ),

        Modulo(
            id = 4,
            nome = "Sistemas de xestión empresarial",
            codigo = "SGE",
            unidades = listOf(
                "UD1. Planificación",
                "UD2. Organización",
                "UD3. Xestión de recursos",
                "UD4. Control e reporte",
                "UD5. Mellora continua"
            ),
            superado = true
        )
    )
}

// Cambiar o estado de superación dun módulo


fun cambiarEstadoModulo(
    modulos: List<Modulo>,
    id: Int
): List<Modulo> {


    return modulos.map { modulo ->
      //  modulos[id].copy(superado = !modulos[id].superado)
        if (modulo.id == id) {
            modulo.copy(
                superado = !modulo.superado
            )
        } else {
            modulo
        }
    }
/*    return modulos.map {
        if (it.id == id) {
            it.copy(
                superado = !it.superado
            )
        } else {
            it
        }
    }*/

}



// Cambiar o estado de expansión
fun cambiarExpansionModulo(id: Int, modulos: List<Modulo>): List<Modulo> {

     var mod  = modulos.map { modulo ->
        if (modulo.id == id) {
            modulo.copy(
                expandido = !modulo.expandido
            )
        } else {
            modulo
        }
    }
    return mod
}



// Restablecer os módulos
fun restablecerModulos(
    modulos: List<Modulo>
): List<Modulo> {

    return modulos.map {
        it.copy(superado = false)
    }
}
