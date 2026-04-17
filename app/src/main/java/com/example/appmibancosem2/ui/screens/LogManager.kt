package com.example.appmibancosem2.ui.screens

import android.content.Context
import android.util.Log
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object LogManager {
    private const val NOMBRE_ARCHIVO = "historial_solicitudes.txt"
    private const val TAG = "LogManager"

    // Agrega una línea al final del archivo con timestamp
    fun registrar(contexto: Context, detalle: String) {
        try {
            val archivo = File(contexto.filesDir, NOMBRE_ARCHIVO)
            val timestamp = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(Date())
            val linea = "[$timestamp] $detalle\n"
            
            // Usamos FileOutputStream con append = true para asegurar la escritura
            val fos = FileOutputStream(archivo, true)
            fos.write(linea.toByteArray())
            fos.flush()
            fos.close()
            
            Log.d(TAG, "Registro exitoso: $linea")
        } catch (e: Exception) {
            Log.e(TAG, "Error al registrar: ${e.message}")
        }
    }

    // Devuelve todo el contenido del archivo como String
    fun obtenerHistorial(contexto: Context): String {
        return try {
            val archivo = File(contexto.filesDir, NOMBRE_ARCHIVO)
            if (archivo.exists() && archivo.length() > 0) {
                val contenido = archivo.readText()
                Log.d(TAG, "Historial obtenido, tamaño: ${archivo.length()}")
                contenido
            } else {
                Log.d(TAG, "Archivo no existe o está vacío")
                "Aún no hay solicitudes registradas."
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error al obtener historial: ${e.message}")
            "Error al leer el historial."
        }
    }

    // Elimina el archivo completo
    fun limpiarHistorial(contexto: Context) {
        try {
            val archivo = File(contexto.filesDir, NOMBRE_ARCHIVO)
            if (archivo.exists()) {
                archivo.delete()
                Log.d(TAG, "Historial eliminado")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error al limpiar historial: ${e.message}")
        }
    }
}