package com.example.yenimobiluygulama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.yenimobiluygulama.data.auth.AuthRepository
import com.example.yenimobiluygulama.navigation.NavGraph
import com.example.yenimobiluygulama.navigation.Screen
import com.example.yenimobiluygulama.ui.components.BottomNavBar
import com.example.yenimobiluygulama.ui.theme.YeniMobilUygulamaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AuthRepository.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            YeniMobilUygulamaTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // Routes where bottom nav should be hidden
                val routesWithoutBottomNav = listOf(
                    Screen.Robot.route,
                    Screen.KimlerIcin.route,
                    Screen.Login.route
                )

                val showBottomBar = currentRoute !in routesWithoutBottomNav &&
                        !(currentRoute?.startsWith(Screen.RecipeDetail.route) ?: false)

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        if (showBottomBar) {
                            BottomNavBar(navController = navController)
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        NavGraph(navController = navController)
                    }
                }
            }
        }
    }
}