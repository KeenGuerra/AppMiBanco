package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TransaccionesScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            MiBancoTopBar(
                titulo = "Movimientos",
                mostrarBack = true,
                onBack = onBack
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            // EJERCICIO 2: Lista de Movimientos HU-06
            ListaMovimientos(movimientos = movimientosPrueba)
        }
    }
}
