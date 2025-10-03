package com.example.dividircuentas

import android.widget.Toolbar
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun dividirCuentas() {
    var cantidadText by remember { mutableStateOf("") }
    var personasText by remember { mutableStateOf("") }
    var redondear by remember { mutableStateOf(false) }
    var valoracion by remember { mutableStateOf(0f) }
    var resultado by remember { mutableStateOf<Double?>(null) }
    var totalPagar by remember { mutableStateOf<Double?>(null) }

    fun porcentajePropina(valoracion: Int): Double {
        return when (valoracion) {
            0 -> 0.0
            1 -> 0.5
            2 -> 1.0
            3 -> 1.5
            4 -> 2.0
            5 -> 2.5
            else -> 0.0
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(id = R.string.app_name))
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth()
        ) {

            // Campo Cantidad
            TextField(
                value = cantidadText,
                onValueChange = { cantidadText = it },
                label = { Text(stringResource(id = R.string.label_amount)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Campo Personas
            TextField(
                value = personasText,
                onValueChange = { personasText = it.filter { char -> char.isDigit() } },
                label = { Text(stringResource(id = R.string.label_people)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Text(stringResource(id = R.string.label_tip))
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = redondear,
                    onCheckedChange = {
                        redondear = it
                        if (!redondear) {
                            valoracion = 0f
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            Text(text = stringResource(id = R.string.label_rating, valoracion.toInt()))

            Slider(
                value = valoracion,
                onValueChange = { valoracion = it },
                valueRange = 0f..5f,
                steps = 4,
                enabled = redondear,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val cantidad = cantidadText.toDoubleOrNull()
                    val personas = personasText.toIntOrNull()

                    if (cantidad != null && personas != null && personas > 0) {
                        val propina = cantidad * porcentajePropina(valoracion.toInt())
                        val total = cantidad + propina
                        val pagoPersona = if (redondear) ceil(total) else total
                        resultado = pagoPersona / personas
                        totalPagar = pagoPersona
                    } else {
                        resultado = null
                        totalPagar = null
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(id = R.string.button_calculate))
            }

            Spacer(modifier = Modifier.height(24.dp))

            resultado?.let { res ->
                totalPagar?.let { total ->
                    Text(text = stringResource(id = R.string.total_to_pay, total))
                }
                Text(text = stringResource(id = R.string.each_person_pays, res))
            }
        }
    }
}
