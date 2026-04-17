package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.NavyPrimary
import com.example.appmibancosem2.ui.theme.GreenPositive

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioPago() {
    // Estado del formulario
    var servicio by remember { mutableStateOf("") }
    var contrato by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var expandido by remember { mutableStateOf(false) }
    var mostrarErrores by remember { mutableStateOf(false) }

    val listaServicios = listOf("Luz del Sur", "Sedapal", "Movistar Hogar", "Claro Fiber")

    // Validaciones individuales
    val servicioValido = servicio.isNotEmpty()
    val contratoValido = contrato.length >= 6
    val montoValido = monto.toDoubleOrNull()?.let { it > 0 } ?: false

    // Formulario completo solo si todos son validos
    val formularioValido = servicioValido && contratoValido && montoValido

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Pago de Servicios",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = NavyPrimary
        )

        // 1. Spinner de servicios (ExposedDropdownMenuBox)
        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = { expandido = !expandido }
        ) {
            OutlinedTextField(
                value = servicio,
                onValueChange = {},
                readOnly = true,
                label = { Text("Seleccionar Servicio") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                isError = mostrarErrores && !servicioValido,
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                listaServicios.forEach { srv ->
                    DropdownMenuItem(
                        text = { Text(srv) },
                        onClick = {
                            servicio = srv
                            expandido = false
                        }
                    )
                }
            }
        }

        // 2. EditText de contrato (OutlinedTextField)
        OutlinedTextField(
            value = contrato,
            onValueChange = { contrato = it },
            label = { Text("Número de Contrato") },
            placeholder = { Text("Mínimo 6 dígitos") },
            isError = mostrarErrores && !contratoValido,
            supportingText = {
                if (mostrarErrores && !contratoValido) {
                    Text("El contrato debe tener al menos 6 caracteres")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        // 3. EditText de monto (OutlinedTextField)
        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto a Pagar") },
            prefix = { Text("S/ ") },
            isError = mostrarErrores && !montoValido,
            supportingText = {
                if (mostrarErrores && !montoValido) {
                    Text("Ingresa un monto válido mayor a 0")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 4. Boton 'Pagar' (habilitación dinámica)
        Button(
            onClick = {
                if (formularioValido) {
                    // Acción de pagar
                } else {
                    mostrarErrores = true
                }
            },
            enabled = formularioValido,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (formularioValido) NavyPrimary else Color.Gray
            )
        ) {
            Text("Confirmar Pago", fontWeight = FontWeight.Bold)
        }

        // 6. BONUS: SnackBar o superficie de confirmación
        if (formularioValido) {
            Surface(
                color = GreenPositive.copy(alpha = 0.1f),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = GreenPositive)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("✓ Listo para confirmar", color = GreenPositive, fontWeight = FontWeight.SemiBold)
                }
            }

            // 5. Card de resumen
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Resumen de Operación", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Servicio:")
                        Text(servicio, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Contrato:")
                        Text(contrato, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total a Pagar:")
                        Text("S/ %,.2f".format(monto.toDoubleOrNull() ?: 0.0), color = NavyPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
