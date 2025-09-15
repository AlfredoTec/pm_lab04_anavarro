package com.tecsup.pm_lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tecsup.pm_lab04.ui.theme.Pm_lab04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pm_lab04Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Actividad 01: Formulario de Registro
        item { RegistrationForm() }

        item { Spacer(modifier = Modifier.height(32.dp)) }

        // Actividad 02: Contadores con remember vs rememberSaveable
        item { CountersComparison() }
    }
}

// Actividad 01: Formulario de Registro
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationForm() {
    var nombre by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var suscribirseBoletin by rememberSaveable { mutableStateOf(false) }
    var registroExitoso by rememberSaveable { mutableStateOf(false) }
    var showError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .border(2.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Formulario de Registro",
            style = MaterialTheme.typography.headlineSmall
        )

        LabelAndField(
            label = "Nombre *",
            value = nombre,
            onValueChange = { nombre = it },
            placeholder = "Ingrese su nombre"
        )

        LabelAndField(
            label = "Email *",
            value = email,
            onValueChange = { email = it },
            placeholder = "ingrese@email.com",
            keyboardType = KeyboardType.Email
        )

        // Checkbox para suscribirse al boletín
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = suscribirseBoletin,
                onCheckedChange = { suscribirseBoletin = it }
            )
            Text(
                text = "Suscribirme al boletín",
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // Botón de Registrar - AHORA FUNCIONAL
        Button(
            onClick = {
                if (nombre.isNotEmpty() && email.isNotEmpty()) {
                    registroExitoso = true
                    showError = false
                    // Aquí podrías agregar lógica para enviar los datos
                } else {
                    showError = true
                    registroExitoso = false
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Registrar")
        }

        // Mensaje de error
        if (showError) {
            Text(
                text = "Por favor, complete todos los campos obligatorios",
                color = Color.Red,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Mensaje de éxito
        if (registroExitoso) {
            Text(
                text = "Registro exitoso!" + if (suscribirseBoletin) " Te has suscrito al boletín." else "",
                color = Color.Green,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Panel de Resultado - AHORA MUESTRA LA SUSCRIPCIÓN
        ResultPanel(
            nombre = nombre,
            email = email,
            suscribirseBoletin = suscribirseBoletin,
            registroExitoso = registroExitoso
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabelAndField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ResultPanel(
    nombre: String,
    email: String,
    suscribirseBoletin: Boolean,
    registroExitoso: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray.copy(alpha = 0.3f))
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "RESULTADO:",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text("Nombre: ${if (nombre.isEmpty()) "No ingresado" else nombre}")
        Text("Email: ${if (email.isEmpty()) "No ingresado" else email}")
        Text("Suscrito al boletín: ${if (suscribirseBoletin) "Sí" else "No"}")
        Text("Estado registro: ${if (registroExitoso) "Exitoso" else "Pendiente"}")
    }
}

// Actividad 02: Contadores con remember vs rememberSaveable
@Composable
fun CountersComparison() {
    var isLocked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .border(2.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Comparación de Contadores",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Botón de bloqueo
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Estado de bloqueo",
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("Bloquear Contadores")
            Switch(
                checked = isLocked,
                onCheckedChange = { isLocked = it }
            )
        }

        if (isLocked) {
            Text(
                text = "Los contadores están bloqueados",
                color = Color.Red,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Contador con remember (no persiste)
            CounterWithRemember(
                label = "Contador remember",
                isLocked = isLocked
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Contador con rememberSaveable (persiste)
            CounterWithRememberSaveable(
                label = "Contador rememberSaveable",
                isLocked = isLocked
            )
        }
    }
}

@Composable
fun CounterWithRemember(
    label: String,
    isLocked: Boolean
) {
    var count by remember { mutableStateOf(0) }

    CounterComponent(
        label = label,
        count = count,
        isLocked = isLocked,
        onIncrement = { if (!isLocked) count++ },
        onDecrement = { if (!isLocked) count-- }
    )
}

@Composable
fun CounterWithRememberSaveable(
    label: String,
    isLocked: Boolean
) {
    var count by rememberSaveable { mutableStateOf(0) }

    CounterComponent(
        label = label,
        count = count,
        isLocked = isLocked,
        onIncrement = { if (!isLocked) count++ },
        onDecrement = { if (!isLocked) count-- }
    )
}

@Composable
fun CounterComponent(
    label: String,
    count: Int,
    isLocked: Boolean,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = count.toString(),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onDecrement,
                enabled = !isLocked,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLocked) Color.Gray else MaterialTheme.colorScheme.primary
                )
            ) {
                Text("-")
            }

            Button(
                onClick = onIncrement,
                enabled = !isLocked,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLocked) Color.Gray else MaterialTheme.colorScheme.primary
                )
            ) {
                Text("+")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Pm_lab04Theme {
        AppContent()
    }
}