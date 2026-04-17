package com.example.appmibancosem2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmibancosem2.ui.theme.NavyMid
import com.example.appmibancosem2.ui.theme.NavyPrimary
import com.example.appmibancosem2.ui.theme.GoldLight

@Composable
fun TarjetaCuentaCustom(
    nombre: String,
    numero: String,
    saldo: Double,
    tipo: String
) {
    // 3. Usa Box como contenedor con fondo degradado (Brush.horizontalGradient) 
    // con los colores NavyPrimary y NavyMid
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(NavyPrimary, NavyMid)
                    )
                )
                .padding(24.dp)
        ) {
            // 4. Dentro del Box, usa Column para organizar verticalmente: 
            // badge de tipo, numero enmascarado (****xxxx) y saldo formateado (S/ x,xxx.xx)
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // 5. Agrega un icono de tarjeta (Icons.Default.CreditCard) en la esquina superior derecha 
                // usando Row con Arrangement.SpaceBetween
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Badge de tipo
                    Surface(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = tipo.uppercase(),
                            color = GoldLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    // Icono de tarjeta
                    Icon(
                        imageVector = Icons.Default.CreditCard,
                        contentDescription = "Tarjeta",
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.size(32.dp)
                    )
                }

                Column {
                    // Numero enmascarado (****xxxx)
                    Text(
                        text = "****${numero.takeLast(4)}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 20.sp,
                        letterSpacing = 4.sp,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))

                    // Saldo formateado (S/ x,xxx.xx)
                    Text(
                        text = "S/ %,.2f".format(saldo),
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Text(
                        text = nombre.uppercase(),
                        color = Color.White.copy(alpha = 0.5f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTarjetaCuenta() {
    Box(modifier = Modifier.padding(16.dp)) {
        TarjetaCuentaCustom(
            nombre = "Carlos Lopez",
            numero = "0194521",
            saldo = 4250.0,
            tipo = "corriente"
        )
    }
}
