package com.naufalabdullah0109.assesment1.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("homeScreen")
    data object Profile : Screen("profileScreen")
}