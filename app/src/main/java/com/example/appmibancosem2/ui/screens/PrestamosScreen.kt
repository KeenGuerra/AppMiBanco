package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PrestamosScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { 
            MiBancoTopBar(
                titulo = "Simulador de Préstamos", 
                mostrarBack = true, 
                onBack = onBack
            ) 
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            // EJERCICIO 4: Simulador de Préstamos HU-10
            SimuladorPrestamoScreen()
        }
    }
}
