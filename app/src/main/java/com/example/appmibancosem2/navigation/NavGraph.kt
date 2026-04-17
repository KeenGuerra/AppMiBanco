package com.example.appmibancosem2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.appmibancosem2.ui.screens.*

@Composable
fun MiBancoNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToTransacciones = { navController.navigate(Screen.Transacciones.route) },
                onNavigateToPagos = { navController.navigate(Screen.Pagos.route) },
                onNavigateToPrestamos = { navController.navigate(Screen.Prestamos.route) },
                onNavigateToAhorro = { navController.navigate(Screen.Ahorro.route) },
                onNavigateToSolicitudCredito = { navController.navigate(Screen.SolicitudCredito.route) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Transacciones.route) {
            TransaccionesScreen(onBack = { navController.popBackStack() })
        }
        
        composable(Screen.Pagos.route) {
            PagosScreen(onBack = { navController.popBackStack() })
        }
        
        composable(Screen.Prestamos.route) {
            PrestamosScreen(onBack = { navController.popBackStack() })
        }
        
        composable(Screen.Ahorro.route) {
            AhorroScreen(onBack = { navController.popBackStack() })
        }

        // NUEVO: Solicitud de Crédito
        composable(Screen.SolicitudCredito.route) {
            SolicitudCreditoScreen(onBack = { navController.popBackStack() })
        }
    }
}
