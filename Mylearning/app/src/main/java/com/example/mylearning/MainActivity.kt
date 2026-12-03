package com.example.mylearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import com.example.mylearning.datos.Modulo
import com.example.mylearning.datos.cambiarEstadoModulo
import com.example.mylearning.datos.cambiarExpansionModulo
import com.example.mylearning.ui.MyLearningScreen
import com.example.mylearning.ui.theme.MylearningTheme
import com.example.mylearning.datos.listaModulosInicial
import com.example.mylearning.datos.restablecerModulos

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MylearningTheme {

                MyLearningApp()

            }
        }
    }
}


@Composable
fun MyLearningApp() {

    // Estado dos módulos
    var modulos by rememberSaveable() {
        mutableStateOf(listaModulosInicial())
    }

//    var modulos = rememberSaveable {
//        mutableStateListOf<Modulo>().apply {
//            addAll(listaModulosInicial())
//        }
//    }


/*    // Estado dos módulos despregados
    var modulosExpandidos by remember {
        mutableStateOf(setOf<Int>())
    }*/
/*
    // Cambiar o estado de superación
    fun cambiarEstadoModulo(id: Int) {
        modulos = modulos.map { modulo ->
            if (modulo.id == id) {
                modulo.copy(
                    superado = !modulo.superado
                )
            } else {
                modulo
            }
        }
    }

    // Despregamento e contracción
    fun cambiarExpansion(id: Int) {

        modulosExpandidos =
            if (id in modulosExpandidos) {
                modulosExpandidos - id
            } else {
                modulosExpandidos + id
            }
    }

    // Restablecer todos os estados
    fun restablecer() {
        modulos = modulos.map {
            it.copy(superado = false)
        }

        modulosExpandidos = emptySet()
    }*/

    // Composición da pantalla
    MyLearningScreen(
        modulos = modulos,
       // modulosExpandidos = modulosExpandidos,

        onCambiarEstado = { id, modulosRecibidos->
            modulos = cambiarEstadoModulo(
                      modulosRecibidos,
                      id
                      )
        },

        onCambiarExpansion = { id, modulosRecibidos ->
                modulos = cambiarExpansionModulo(
                                    id,
                                     modulosRecibidos,
                                    )
        },

        onRestablecer = {
            modulos = restablecerModulos(modulos)
        }
    )
}


