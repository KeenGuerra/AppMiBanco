package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PagosScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { 
            MiBancoTopBar(
                titulo = "Pagar Servicios", 
                mostrarBack = true, 
                onBack = onBack
            ) 
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            // EJERCICIO 3: Formulario de Pago con Validación HU-08
            FormularioPago()
        }
    }
}
