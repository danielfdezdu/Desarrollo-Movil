package com.example.mylearningBase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.example.mylearningBase.ui.theme.MylearningTheme



/*
* A secuencia de chamadas para completar a actividades será:
* MyLearningApp() -> MyLearningScreen() |-> Resumo()
*                                       |-> InfoModulos() -> UnidadesItem()
* */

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

    TODO()

    // Estado dos módulos: Inicializar o estado cos datos como estado mutable (MutableStateOf).

    //Invocar a MyLearningScreen, pasando como parámetros a lista de módulos e as funcións que permitirán cambiar o estado dos módulos.

}


