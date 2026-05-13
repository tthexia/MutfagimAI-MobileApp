package com.example.yenimobiluygulama.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.yenimobiluygulama.data.auth.AuthRepository
import com.example.yenimobiluygulama.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    // startDestination her zaman Home — ister giriş yapılmış olsun ister olmasın.
    // Login gerekirse Home composable LaunchedEffect ile yönlendirir.
    // Bu sayede bottom nav popUpTo(Home) her durumda doğru çalışır.
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Home.route) {
            // Auth gate
            LaunchedEffect(Unit) {
                if (!AuthRepository.isLoggedIn()) {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            }
            HomeScreen(navController = navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(Screen.Recipes.route) {
            RecipeListScreen(navController = navController)
        }
        composable(
            route = "${Screen.RecipeDetail.route}/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: 0
            RecipeDetailScreen(navController = navController, recipeId = recipeId)
        }
        composable(Screen.Robot.route) {
            RobotScreen(navController = navController)
        }
        composable(Screen.KimlerIcin.route) {
            KimlerIcinScreen(navController = navController)
        }
        composable(Screen.Siparis.route) {
            SiparisScreen(navController = navController)
        }
        composable(Screen.Profil.route) {
            ProfilScreen(navController = navController)
        }
        composable(
            route = "${Screen.Oneri.route}/{kullaniciId}",
            arguments = listOf(navArgument("kullaniciId") { type = NavType.StringType })
        ) { backStackEntry ->
            val kullaniciId = backStackEntry.arguments?.getString("kullaniciId") ?: ""
            OneriScreen(navController = navController, kullaniciId = kullaniciId)
        }
    }
}
