package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.NavyPrimary
import com.example.appmibancosem2.ui.theme.GoldAccent
import com.example.appmibancosem2.ui.theme.GoldLight

// 1. Función calcularCuota (Amortización Francesa)
fun calcularCuota(monto: Double, plazoMeses: Int, tasaAnual: Double): Double {
    val r = tasaAnual / 100.0 / 12.0 // tasa mensual decimal
    val n = plazoMeses.toDouble()
    if (r == 0.0) return monto / n
    val factor = Math.pow(1 + r, n)
    return monto * (r * factor) / (factor - 1)
}

data class AmortizacionFila(
    val mes: Int,
    val cuota: Double,
    val capital: Double,
    val interes: Double,
    val saldo: Double
)

fun generarTablaAmortizacion(monto: Double, plazoMeses: Int, tasaAnual: Double, limite: Int = 6): List<AmortizacionFila> {
    val r = tasaAnual / 100.0 / 12.0
    val cuota = calcularCuota(monto, plazoMeses, tasaAnual)
    var saldoRestante = monto
    val tabla = mutableListOf<AmortizacionFila>()
    
    for (mes in 1..plazoMeses) {
        val interesMes = saldoRestante * r
        val capitalMes = cuota - interesMes
        saldoRestante -= capitalMes
        
        if (mes <= limite) {
            tabla.add(AmortizacionFila(mes, cuota, capitalMes, interesMes, if (saldoRestante < 0.01) 0.0 else saldoRestante))
        }
    }
    return tabla
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimuladorPrestamoScreen() {
    var monto by remember { mutableStateOf(5000f) }
    
    val plazos = listOf(6, 12, 24, 36)
    var plazoSeleccionado by remember { mutableStateOf(12) }
    
    val tasas = listOf(18, 24, 30)
    var tasaSeleccionada by remember { mutableStateOf(24) }

    val cuotaMensual = calcularCuota(monto.toDouble(), plazoSeleccionado, tasaSeleccionada.toDouble())
    val totalPagar = cuotaMensual * plazoSeleccionado
    val interesesTotales = totalPagar - monto

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Simulador de Préstamos", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)

        // 2. Slider para el monto
        Column {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Monto del préstamo", fontWeight = FontWeight.Medium)
                Text("S/ %,.0f".format(monto), fontWeight = FontWeight.Bold, color = NavyPrimary)
            }
            Slider(
                value = monto,
                onValueChange = { monto = it },
                valueRange = 1000f..50000f,
                steps = 49,
                colors = SliderDefaults.colors(
                    thumbColor = NavyPrimary,
                    activeTrackColor = NavyPrimary
                )
            )
        }

        // 3. Chips para el plazo
        Text("Plazo (meses)", fontWeight = FontWeight.Medium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            plazos.forEach { p ->
                FilterChip(
                    selected = plazoSeleccionado == p,
                    onClick = { plazoSeleccionado = p },
                    label = { Text("$p m") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NavyPrimary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // 4. Chips para la tasa
        Text("Tasa Anual (%)", fontWeight = FontWeight.Medium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tasas.forEach { t ->
                FilterChip(
                    selected = tasaSeleccionada == t,
                    onClick = { tasaSeleccionada = t },
                    label = { Text("$t %") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GoldAccent,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // 6. Card de resultados
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = NavyPrimary)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("CUOTA MENSUAL ESTIMADA", color = GoldLight, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("S/ %,.2f".format(cuotaMensual), color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                
                HorizontalDivider(color = Color.White.copy(alpha = 0.2f), modifier = Modifier.padding(vertical = 4.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Total a pagar", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                        Text("S/ %,.2f".format(totalPagar), color = GoldLight, fontWeight = FontWeight.Bold)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Intereses totales", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                        Text("S/ %,.2f".format(interesesTotales), color = GoldLight, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // 7. DESAFIO: Tabla de amortización (primeras 6 cuotas)
        Text("Cronograma de Pagos (Primeros 6 meses)", fontWeight = FontWeight.Bold, color = NavyPrimary)
        
        Column(
            modifier = Modifier.fillMaxWidth().background(Color.White).padding(8.dp)
        ) {
            // Cabecera
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                Text("Mes", Modifier.weight(0.5f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text("Cuota", Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text("Capital", Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text("Interés", Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            
            val tabla = generarTablaAmortizacion(monto.toDouble(), plazoSeleccionado, tasaSeleccionada.toDouble())
            tabla.forEach { fila ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Text(fila.mes.toString(), Modifier.weight(0.5f), fontSize = 12.sp)
                    Text("%.2f".format(fila.cuota), Modifier.weight(1f), fontSize = 12.sp)
                    Text("%.2f".format(fila.capital), Modifier.weight(1f), fontSize = 12.sp)
                    Text("%.2f".format(fila.interes), Modifier.weight(1f), fontSize = 12.sp)
                }
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
            }
        }
    }
}
