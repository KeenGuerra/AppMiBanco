package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.GreenPositive
import com.example.appmibancosem2.ui.theme.NavyPrimary
import java.util.*

// Lógica de proyección
fun calcularMesesParaMeta(
    saldoActual: Double,
    metaAhorro: Double,
    tasaAnual: Double,
    depositoMensual: Double
): Int {
    val tasaMensual = tasaAnual / 100.0 / 12.0
    var saldo = saldoActual
    var meses = 0
    while (saldo < metaAhorro && meses < 360) { // max 30 años
        val interes = saldo * tasaMensual
        saldo += (interes + depositoMensual)
        meses++
    }
    return meses
}

data class ProyeccionMes(
    val mes: Int,
    val deposito: Double,
    val interes: Double,
    val saldo: Double
)

fun generarProyeccion6Meses(
    saldoActual: Double,
    tasaAnual: Double,
    depositoMensual: Double
): List<ProyeccionMes> {
    val tasaMensual = tasaAnual / 100.0 / 12.0
    val proyeccion = mutableListOf<ProyeccionMes>()
    var saldo = saldoActual
    for (i in 1..6) {
        val interes = saldo * tasaMensual
        saldo += (interes + depositoMensual)
        proyeccion.add(ProyeccionMes(i, depositoMensual, interes, saldo))
    }
    return proyeccion
}

@Composable
fun MetaAhorro(
    saldoActual: Double,
    metaAhorro: Double,
    tasaInteres: Double,
    depositoMensual: Double
) {
    val pct = (saldoActual / metaAhorro).coerceIn(0.0, 1.0).toFloat()
    val falta = metaAhorro - saldoActual
    val mesesParaMeta = calcularMesesParaMeta(saldoActual, metaAhorro, tasaInteres, depositoMensual)
    
    val mensajeMotivacional = when {
        pct > 0.75f -> "¡Casi lo logras! 🚀"
        pct > 0.50f -> "¡Vas muy bien! 💪"
        pct > 0.25f -> "¡Buen comienzo! ✨"
        else -> "¡Cada sol cuenta! 🌱"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Mi Meta de Ahorro",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = NavyPrimary
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "S/ %,.2f".format(saldoActual),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPositive
                    )
                    Text(
                        text = "de S/ %,.0f".format(metaAhorro),
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 3. Barra de progreso personalizada
                LinearProgressIndicator(
                    progress = { pct },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp)),
                    color = GreenPositive,
                    trackColor = Color.LightGray.copy(alpha = 0.3f),
                    strokeCap = StrokeCap.Round
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${(pct * 100).toInt()}% completado", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Text(mensajeMotivacional, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)
                }
            }
        }

        // 4. Info de lo que falta
        Surface(
            color = NavyPrimary.copy(alpha = 0.05f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Te faltan S/ %,.2f para tu meta".format(falta),
                    fontWeight = FontWeight.SemiBold,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                // 5. Proyección
                Text(
                    text = "Alcanzarás tu meta en $mesesParaMeta meses",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
            }
        }

        // 6. Tabla de proyección
        Text(
            text = "Proyección próximos 6 meses",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                // Cabecera Tabla
                Row(
                    modifier = Modifier.fillMaxWidth().background(Color.LightGray.copy(alpha = 0.1f)).padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Mes", Modifier.weight(0.5f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Text("Depósito", Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.End)
                    Text("Interés", Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.End)
                    Text("Saldo", Modifier.weight(1.2f), fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.End)
                }

                val proyecciones = generarProyeccion6Meses(saldoActual, tasaInteres, depositoMensual)
                proyecciones.forEach { p ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Mes ${p.mes}", Modifier.weight(0.5f), fontSize = 12.sp)
                        Text("%.2f".format(p.deposito), Modifier.weight(1f), fontSize = 12.sp, textAlign = TextAlign.End)
                        Text("%.2f".format(p.interes), Modifier.weight(1f), fontSize = 12.sp, textAlign = TextAlign.End)
                        Text("%.2f".format(p.saldo), Modifier.weight(1.2f), fontSize = 12.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End)
                    }
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                }
            }
        }
    }
}
