package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.GreenPositive
import com.example.appmibancosem2.ui.theme.RedNegative

// 1. Data class Movimiento
data class Movimiento(val descripcion: String, val monto: Double, val tipo: String)

// 2. Lista de 6 movimientos de prueba
val movimientosPrueba = listOf(
    Movimiento("Pago de Luz ENEL", 120.50, "debito"),
    Movimiento("Abono de Haberes", 2500.00, "credito"),
    Movimiento("Supermercado Metro", 345.20, "debito"),
    Movimiento("Transferencia Recibida", 150.00, "credito"),
    Movimiento("Pago suscripción Netflix", 44.90, "debito"),
    Movimiento("Premio Sorteo Mi Banco", 100.00, "credito")
)

@Composable
fun ListaMovimientos(movimientos: List<Movimiento>) {
    // 7. BONUS: Contador de débitos y créditos
    val debitos = movimientos.count { it.tipo == "debito" }
    val creditos = movimientos.count { it.tipo == "credito" }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA))
        ) {
            Text(
                text = "$debitos débitos | $creditos créditos",
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
        }

        // 6. LazyColumn con Divider
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)
        ) {
            items(movimientos) { mov ->
                ItemMovimiento(movimiento = mov)
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = Color(0xFFEEEEEE))
            }
        }
    }
}

@Composable
fun ItemMovimiento(movimiento: Movimiento) {
    val esDebito = movimiento.tipo == "debito"
    // 4. Colores condicionales
    val colorMonto = if (esDebito) RedNegative else GreenPositive
    // 5. Prefijos condicionales
    val prefijo = if (esDebito) "- S/ " else "+ S/ "
    
    val icono = if (esDebito) Icons.Default.Payments else Icons.Default.Savings

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 3. Icono circular + descripción + monto
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(colorMonto.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = colorMonto,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = movimiento.descripcion,
            modifier = Modifier.weight(1f),
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = "$prefijo${"%,.2f".format(movimiento.monto)}",
            color = colorMonto,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}
