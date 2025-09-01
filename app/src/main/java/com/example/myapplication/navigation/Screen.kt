package com.example.myapplication.navigation

import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object MetalPrices : Screen("metal_prices")
    object CreateQuery : Screen("create_query")
    object Orders : Screen("orders")
    object OrderDetail : Screen("order_detail/{orderId}") {
        fun createRoute(orderId: String) = "order_detail/$orderId"
        
        val arguments = listOf(
            navArgument("orderId") {
                type = NavType.StringType
            }
        )
    }
    object Payments : Screen("payments")
    object Settings : Screen("settings")
}
