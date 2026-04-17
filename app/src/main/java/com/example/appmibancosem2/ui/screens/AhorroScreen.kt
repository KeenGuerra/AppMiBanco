package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AhorroScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { 
            MiBancoTopBar(
                titulo = "Mis Ahorros", 
                mostrarBack = true, 
                onBack = onBack
            ) 
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            // EJERCICIO 5: Meta de Ahorro HU-12
            MetaAhorro(
                saldoActual = 12875.50,
                metaAhorro = 20000.00,
                tasaInteres = 3.5,
                depositoMensual = 500.00
            )
        }
    }
}
