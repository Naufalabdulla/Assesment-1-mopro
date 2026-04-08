package com.naufalabdullah0109.assesment1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.naufalabdullah0109.assesment1.ui.screen.homeDetail
import com.naufalabdullah0109.assesment1.ui.screen.ProfileTop

@Composable
fun Navigation(navController: NavHostController = rememberNavController()){
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
    ){
        composable(route = Screen.Home.route){
            homeDetail(navController)
        }
        composable(route = Screen.Profile.route){
            ProfileTop(navController)
        }
    }
}