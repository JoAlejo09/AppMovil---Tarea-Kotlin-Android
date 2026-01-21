package com.example.apptarea

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.apptarea.ui.theme.AppTareaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTareaTheme {
                val context = LocalContext.current
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Menú de Tránsito", style = MaterialTheme.typography.headlineMedium)
                    Spacer(modifier = Modifier.height(30.dp))

                    Button(
                        onClick = {
                            val intent = Intent(context, AccidentRegisterActivity::class.java)
                            context.startActivity(intent)
                        },
                        modifier = Modifier.padding(16.dp).fillMaxWidth(0.8f)
                    ) {
                        Text("Ir a Registrar Accidente")
                    }
                }
            }
        }
    }
}