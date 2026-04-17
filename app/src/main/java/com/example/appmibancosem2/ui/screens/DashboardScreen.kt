package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.data.model.DemoData
import com.example.appmibancosem2.ui.theme.*

@Composable
fun DashboardScreen(
    onNavigateToTransacciones: () -> Unit,
    onNavigateToPagos: () -> Unit,
    onNavigateToPrestamos: () -> Unit,
    onNavigateToAhorro: () -> Unit,
    onNavigateToSolicitudCredito: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = { 
            MiBancoTopBar(
                titulo = "Mi Banco",
                mostrarLogout = true,
                onLogout = onLogout
            ) 
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Hola, ${DemoData.cuenta.titular.split(" ")[0]}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // EJERCICIO 1: Tarjeta Personalizada HU-04
                TarjetaCuentaCustom(
                    nombre = DemoData.cuenta.titular,
                    numero = DemoData.cuenta.numero,
                    saldo = DemoData.cuenta.saldo,
                    tipo = DemoData.cuenta.tipo
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            item {
                Text("Accesos Rápidos", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BotonAccesoRapido(
                        icon = Icons.Default.ReceiptLong,
                        label = "Movimientos",
                        color = NavyPrimary,
                        onClick = onNavigateToTransacciones
                    )
                    BotonAccesoRapido(
                        icon = Icons.Default.Payments,
                        label = "Pagar",
                        color = GreenPositive,
                        onClick = onNavigateToPagos
                    )
                    BotonAccesoRapido(
                        icon = Icons.Default.AccountBalance,
                        label = "Préstamos",
                        color = GoldAccent,
                        onClick = onNavigateToPrestamos
                    )
                    BotonAccesoRapido(
                        icon = Icons.Default.Savings,
                        label = "Ahorro",
                        color = NavyLight,
                        onClick = onNavigateToAhorro
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    BotonAccesoRapido(
                        icon = Icons.Default.RequestPage,
                        label = "Crédito",
                        color = GreenPositive,
                        onClick = onNavigateToSolicitudCredito
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Últimos Movimientos", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    TextButton(onClick = onNavigateToTransacciones) {
                        Text("Ver todo")
                    }
                }
            }
            
            // Usando los items del Ejercicio 2 (con filtro de color)
            items(movimientosPrueba.take(3)) { mov ->
                ItemMovimiento(movimiento = mov)
                HorizontalDivider(color = Color(0xFFEEEEEE))
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
