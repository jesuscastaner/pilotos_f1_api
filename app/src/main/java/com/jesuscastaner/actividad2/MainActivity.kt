package com.jesuscastaner.actividad2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jesuscastaner.actividad2.ui.theme.Actividad2Theme

/**
 * Punto de entrada de la aplicacion.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad2Theme {
                DriversScreen(viewModel = DriverViewModel())
            }
        }
    }
}
