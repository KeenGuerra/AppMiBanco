package com.example.appmibancosem2.data.model

import java.text.NumberFormat
import java.util.Locale

data class Cuenta(
    val numero: String,
    val tipo: String,
    val saldo: Double,
    val titular: String
)

data class Transaccion(
    val descripcion: String,
    val fecha: String,
    val monto: Double,
    val categoria: String = ""
) {
    fun esDebito() = monto < 0
    fun montoFormateado(): String {
        val fmt = NumberFormat.getNumberInstance(Locale("es", "PE"))
        fmt.minimumFractionDigits = 2
        fmt.maximumFractionDigits = 2
        return "S/ ${fmt.format(kotlin.math.abs(monto))}"
    }
}

data class SimuladorPrestamo(
    val monto: Double,
    val tasaAnual: Double,
    val cuotas: Int
) {
    fun calcularCuota(): Double {
        val r = tasaAnual / 12.0 / 100.0
        if (r == 0.0) return monto / cuotas
        val factor = Math.pow(1 + r, cuotas.toDouble())
        return monto * (r * factor) / (factor - 1)
    }
}

data class Servicio(val nombre: String)
data class Ahorro(val nombre: String, val saldo: Double, val meta: Double) {
    fun porcentaje() = (saldo / meta).coerceIn(0.0, 1.0).toFloat()
}

object DemoData {
    val cuenta = Cuenta("191-98765432-0-12", "Ahorros Soles", 2450.80, "JUAN PEREZ")
    
    val transacciones = listOf(
        Transaccion("Supermercado Metro", "Hoy, 10:30 AM", -145.60, "Compras"),
        Transaccion("Transferencia Recibida", "Ayer, 6:15 PM", 500.00, "Ingresos"),
        Transaccion("Pago de Luz Luz del Sur", "24 Mar", -89.00, "Servicios"),
        Transaccion("Retiro Cajero", "23 Mar", -200.00, "Efectivo"),
        Transaccion("Abono de Haberes", "20 Mar", 3200.00, "Sueldo")
    )
    
    val servicios = listOf(
        Servicio("Luz del Sur"),
        Servicio("Sedapal"),
        Servicio("Telefónica Movistar"),
        Servicio("Claro Hogar")
    )
    
    val ahorros = listOf(
        Ahorro("Fondo de Emergencia", 1200.0, 5000.0),
        Ahorro("Viaje a Cusco", 800.0, 2000.0)
    )
}
