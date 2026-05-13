package com.example.yenimobiluygulama.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Dashboard : Screen("dashboard")
    object Recipes : Screen("recipes")
    object RecipeDetail : Screen("recipe_detail")
    object Robot : Screen("robot")
    object KimlerIcin : Screen("kimler_icin")
    object Siparis : Screen("siparis")
    object Oneri : Screen("oneri")
    object Login : Screen("login")
    object Profil : Screen("profil")
}
