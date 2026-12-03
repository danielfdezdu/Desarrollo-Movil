package com.example.mylearningBase.datos


data class Modulo(
    val id: Int,
    val nome: String,
    val codigo: String,
    val unidades: List<String>,
    val superado: Boolean = false,
    val expandido: Boolean = false
)


/*
* Función que devolve un conxunto de datos iniciais para que a app teña datos
* ao inicializarse.
* */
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

/*

Función que recibe a lista de módulos e o id do módulo que se quere cambiar o estado de superación.
Retorna unha nova lista de módulos coa propiedade superado cambiada para o módulo correspondente.

Cambiar o estado de superación do módulo que coincide co ID, pasa de non estar superado a estar superado.
Simplemete aplica para que na visualización se poida ver con unha cor diferente.

* */
fun cambiarEstadoModulo(
    modulos: List<Modulo>,
    id: Int
): List<Modulo> {

        TODO()

}


/*
Función que recibe a lista de módulos e o id do módulo que se quere cambiar o estado de expandido.
Retorna unha nova lista de módulos coa propiedade expandido cambiada para o módulo correspondente.

Cambia a propiedade que identifica se ese módulo se vai visualizar expandido ou non.
Se se visualiza expandido, aparecerá o conxunto de Unidades Didácticas que inclúe o módulo na súa propiedade unidades.
*/
fun cambiarExpansionModulo(
    id: Int,
    modulos: List<Modulo>
): List<Modulo> {

    TODO()

}


/*
Función que recibe como parámetro a lista de módulos e devolve unha nova lista de módulos coa propiedade expandido a false.
*/
fun restablecerModulos(
    modulos: List<Modulo>
): List<Modulo> {

    return modulos.map {
        it.copy(superado = false)
    }
}