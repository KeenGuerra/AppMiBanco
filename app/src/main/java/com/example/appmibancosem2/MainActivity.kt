package com.example.appmibancosem2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.appmibancosem2.navigation.MiBancoNavGraph
import com.example.appmibancosem2.ui.theme.AppMiBancoSem2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppMiBancoSem2Theme {
                val navController = rememberNavController()
                MiBancoNavGraph(navController = navController)
            }
        }
    }
}
