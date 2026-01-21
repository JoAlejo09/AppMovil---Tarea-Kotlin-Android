package com.example.apptarea

import android.content.Context
import android.os.*
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apptarea.ui.theme.AppTareaTheme

class AccidentRegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTareaTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    RegistroAccidenteScreen()
                }
            }
        }
    }
}

@Composable
fun RegistroAccidenteScreen() {
    val context = LocalContext.current

    // Estados para los campos del formulario
    var tipoAccidente by remember { mutableStateOf("") }
    var placaVehiculo by remember { mutableStateOf("") }
    var nombreConductor by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    // Función de Vibración (5 segundos)
    fun ejecutarVibracion() {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as android.os.VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(5000, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(5000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Text(
            text = "Registro de Siniestro",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Campos del Formulario
        OutlinedTextField(
            value = tipoAccidente,
            onValueChange = { tipoAccidente = it },
            label = { Text("Tipo de Accidente (Ej: Choque)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = placaVehiculo,
            onValueChange = { placaVehiculo = it },
            label = { Text("Placa del Vehículo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nombreConductor,
            onValueChange = { nombreConductor = it },
            label = { Text("Nombre del Conductor") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción/Observaciones") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Botón Guardar con funcionalidad de Vibración
        Button(
            onClick = {
                if (tipoAccidente.isBlank() || placaVehiculo.isBlank()) {
                    Toast.makeText(context, "Por favor, llene los campos principales", Toast.LENGTH_SHORT).show()
                } else {
                    ejecutarVibracion()
                    Toast.makeText(context, "Guardando... (Vibrando 5s)", Toast.LENGTH_LONG).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("GUARDAR REPORTE", fontSize = 16.sp)
        }
    }
}
