package com.example.anio_bisiesto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                VerificadorBisiestoScreen()
            }
        }
    }
}

@Composable
fun VerificadorBisiestoScreen() {
    var resultado by remember { mutableStateOf("Click aquí para saber si el año es Bisiesto") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            val calendar = Calendar.getInstance()
            val anio = calendar.get(Calendar.YEAR)

            val esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)

            resultado = if (esBisiesto) {
                "El ano $anio es bisiesto. Fecha actual: ${calendar.time}"
            } else {
                "El ano $anio NO es bisiesto. Fecha actual: ${calendar.time}"
            }
        }) {
            Text("Verificador Bisiesto")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = resultado)
    }
}