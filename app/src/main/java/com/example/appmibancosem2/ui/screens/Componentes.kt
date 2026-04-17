package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.data.model.Cuenta
import com.example.appmibancosem2.data.model.Transaccion
import com.example.appmibancosem2.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiBancoTopBar(
    titulo: String,
    mostrarBack: Boolean = false,
    onBack: () -> Unit = {},
    mostrarLogout: Boolean = false,
    onLogout: () -> Unit = {}
) {
    TopAppBar(
        title = { Text(titulo, color = Color.White, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            if (mostrarBack) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, "Regresar", tint = Color.White)
                }
            }
        },
        actions = {
            if (mostrarLogout) {
                IconButton(onClick = onLogout) {
                    Icon(Icons.Default.Logout, "Cerrar Sesión", tint = Color.White)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = NavyPrimary)
    )
}

@Composable
fun TarjetaCuenta(cuenta: Cuenta, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Box(
            modifier = Modifier
                .background(Brush.horizontalGradient(listOf(NavyPrimary, NavyLight)))
                .padding(24.dp)
        ) {
            Column {
                Text(cuenta.tipo, color = GoldLight, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "S/ ${String.format("%.2f", cuenta.saldo)}",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(cuenta.numero, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                    Text(cuenta.titular, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun BotonAccesoRapido(
    icon: ImageVector,
    label: String,
    color: Color = NavyPrimary,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        FilledIconButton(
            onClick = onClick,
            modifier = Modifier.size(56.dp),
            colors = IconButtonDefaults.filledIconButtonColors(containerColor = color)
        ) {
            Icon(icon, contentDescription = label, tint = Color.White)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun FilaTransaccion(transaccion: Transaccion) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(4.dp, 40.dp)
                .background(
                    color = if (transaccion.esDebito()) RedNegative else GreenPositive,
                    shape = RoundedCornerShape(4.dp)
                )
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(transaccion.descripcion, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Text(transaccion.fecha, fontSize = 12.sp, color = GrayMedium)
        }
        Text(
            text = (if (transaccion.esDebito()) "-" else "+") + transaccion.montoFormateado(),
            color = if (transaccion.esDebito()) RedNegative else GreenPositive,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFEEEEEE))
}
