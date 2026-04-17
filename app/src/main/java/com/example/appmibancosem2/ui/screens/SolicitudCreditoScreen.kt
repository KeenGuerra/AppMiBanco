package com.example.appmibancosem2.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.*

// ── Claves SharedPreferences ─────────────────────────────────────────
private const val PREFS_SOLICITUD = "borrador_solicitud"
private const val KEY_MONTO = "sol_monto"
private const val KEY_PLAZO = "sol_plazo"
private const val KEY_TIPO = "sol_tipo"
private const val KEY_DNI = "sol_dni"

@Composable
fun SolicitudCreditoScreen(onBack: () -> Unit) {
    val contexto = LocalContext.current

    // ── Estado de los 4 campos ───────────────────────────────────────
    var monto by remember { mutableStateOf("") }
    var plazo by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }

    // ── Estado de los diálogos ───────────────────────────────────────
    var mostrarDialogoEnvio by remember { mutableStateOf(false) }
    var mostrarDialogoHistorial by remember { mutableStateOf(false) }
    var mostrarDialogoBorrador by remember { mutableStateOf(false) }
    var mostrarDialogoLimpiarHis by remember { mutableStateOf(false) }
    var textoHistorial by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    // ── Cargar borrador al abrir la pantalla (una sola vez) ──────────
    LaunchedEffect(Unit) {
        val prefs = contexto.getSharedPreferences(PREFS_SOLICITUD, Context.MODE_PRIVATE)
        val m = prefs.getString(KEY_MONTO, "") ?: ""
        val p = prefs.getString(KEY_PLAZO, "") ?: ""
        val t = prefs.getString(KEY_TIPO, "") ?: ""
        val d = prefs.getString(KEY_DNI, "") ?: ""
        
        if (m.isNotEmpty() || p.isNotEmpty() || t.isNotEmpty() || d.isNotEmpty()) {
            monto = m
            plazo = p
            tipo = t
            dni = d
            Toast.makeText(contexto, "Se recuperó tu borrador anterior", Toast.LENGTH_SHORT).show()
        }
    }

    // ── Función: guardar un campo individual en SharedPreferences ────
    fun guardar(clave: String, valor: String) {
        contexto.getSharedPreferences(PREFS_SOLICITUD, Context.MODE_PRIVATE)
            .edit().putString(clave, valor).apply()
    }

    // ── Función: limpiar todos los campos y SharedPreferences ────────
    fun limpiarBorrador() {
        contexto.getSharedPreferences(PREFS_SOLICITUD, Context.MODE_PRIVATE)
            .edit().clear().apply()
        monto = ""; plazo = ""; tipo = ""; dni = ""
    }

    // ── Scaffold con TopBar igual al resto del proyecto ─────────────
    Scaffold(
        topBar = {
            MiBancoTopBar(
                titulo = "Solicitud de Crédito",
                mostrarBack = true,
                onBack = onBack
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Subtítulo informativo
            Text(
                text = "Los campos se guardan automáticamente",
                fontSize = 12.sp,
                color = GoldAccent
            )

            // ── Campos del formulario ────────────────────────────────
            CampoSolicitud(
                label = "Monto solicitado (S/)",
                valor = monto,
                hint = "Ej: 15000",
                teclado = KeyboardType.Number,
                icono = { Icon(Icons.Default.AttachMoney, null, tint = NavyPrimary) },
                onCambia = { monto = it; guardar(KEY_MONTO, it) }
            )

            CampoSolicitud(
                label = "Plazo (meses)",
                valor = plazo,
                hint = "Ej: 24",
                teclado = KeyboardType.Number,
                icono = { Icon(Icons.Default.CalendarMonth, null, tint = NavyPrimary) },
                onCambia = { plazo = it; guardar(KEY_PLAZO, it) }
            )

            CampoSolicitud(
                label = "Tipo de crédito",
                valor = tipo,
                hint = "Personal / Hipotecario / Vehicular",
                teclado = KeyboardType.Text,
                icono = { Icon(Icons.Default.AccountBalance, null, tint = NavyPrimary) },
                onCambia = { tipo = it; guardar(KEY_TIPO, it) }
            )

            CampoSolicitud(
                label = "DNI del solicitante",
                valor = dni,
                hint = "12345678",
                teclado = KeyboardType.Number,
                icono = { Icon(Icons.Default.Badge, null, tint = NavyPrimary) },
                onCambia = {
                    if (it.length <= 8) {
                        dni = it; guardar(KEY_DNI, it)
                    }
                }
            )

            // Mensaje de error de validación
            if (mensajeError.isNotEmpty()) {
                Text(
                    text = mensajeError,
                    color = RedNegative,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(8.dp))

            // ── Botón Enviar Solicitud ───────────────────────────────
            Button(
                onClick = {
                    if (monto.isEmpty() || plazo.isEmpty() || tipo.isEmpty() || dni.isEmpty()) {
                        mensajeError = "Completa todos los campos para enviar."
                    } else {
                        mensajeError = ""
                        mostrarDialogoEnvio = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Enviar Solicitud",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // ── Botón Ver Historial ──────────────────────────────────
            OutlinedButton(
                onClick = {
                    textoHistorial = LogManager.obtenerHistorial(contexto)
                    mostrarDialogoHistorial = true
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Ver Historial de Solicitudes",
                    color = NavyPrimary
                )
            }

            // ── Botón Limpiar Borrador ───────────────────────────────
            TextButton(
                onClick = { mostrarDialogoBorrador = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Limpiar borrador",
                    color = GrayMedium
                )
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // DIÁLOGOS
    // ═══════════════════════════════════════════════════════════════

    // Diálogo: confirmación de envío exitoso
    if (mostrarDialogoEnvio) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEnvio = false },
            title = {
                Text("Solicitud enviada", fontWeight = FontWeight.Bold)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Tu solicitud ha sido registrada.")
                    Spacer(Modifier.height(4.dp))
                    Text("Monto: S/ $monto")
                    Text("Plazo: $plazo meses")
                    Text("Tipo: $tipo")
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val detalle = "Monto: S/ $monto | Plazo: $plazo meses | Tipo: $tipo | DNI: $dni"
                        LogManager.registrar(contexto, detalle)
                        Toast.makeText(contexto, "Solicitud guardada en el historial", Toast.LENGTH_SHORT).show()
                        limpiarBorrador()
                        mostrarDialogoEnvio = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                ) {
                    Text("Aceptar")
                }
            }
        )
    }

    // Diálogo: mostrar historial (Ahora con scroll)
    if (mostrarDialogoHistorial) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoHistorial = false },
            title = {
                Text("Historial de Solicitudes", fontWeight = FontWeight.Bold)
            },
            text = {
                Box(modifier = Modifier.heightIn(max = 400.dp).verticalScroll(rememberScrollState())) {
                    Text(text = textoHistorial, fontSize = 12.sp, color = NavyDark)
                }
            },
            confirmButton = {
                TextButton(onClick = { mostrarDialogoHistorial = false }) {
                    Text("Cerrar", color = NavyPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    mostrarDialogoHistorial = false
                    mostrarDialogoLimpiarHis = true
                }) {
                    Text("Limpiar historial", color = RedNegative)
                }
            }
        )
    }

    // Diálogo: confirmar limpieza del historial
    if (mostrarDialogoLimpiarHis) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoLimpiarHis = false },
            title = { Text("Limpiar historial", fontWeight = FontWeight.Bold) },
            text = { Text("¿Eliminar todo el historial de solicitudes?") },
            confirmButton = {
                Button(
                    onClick = {
                        LogManager.registrar(contexto, "--- Historial limpiado por el usuario ---")
                        LogManager.limpiarHistorial(contexto)
                        Toast.makeText(contexto, "Historial eliminado", Toast.LENGTH_SHORT).show()
                        mostrarDialogoLimpiarHis = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RedNegative)
                ) {
                    Text("Sí, eliminar")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { mostrarDialogoLimpiarHis = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // Diálogo: confirmar limpieza del borrador
    if (mostrarDialogoBorrador) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoBorrador = false },
            title = { Text("Limpiar borrador", fontWeight = FontWeight.Bold) },
            text = { Text("¿Borrar los datos del formulario?") },
            confirmButton = {
                Button(
                    onClick = {
                        limpiarBorrador()
                        Toast.makeText(contexto, "Borrador limpiado", Toast.LENGTH_SHORT).show()
                        mostrarDialogoBorrador = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RedNegative)
                ) {
                    Text("Sí")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { mostrarDialogoBorrador = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun CampoSolicitud(
    label: String,
    valor: String,
    hint: String,
    teclado: KeyboardType,
    icono: @Composable () -> Unit,
    onCambia: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambia,
        label = { Text(label) },
        placeholder = { Text(hint, color = GrayMedium) },
        leadingIcon = icono,
        keyboardOptions = KeyboardOptions(keyboardType = teclado),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}