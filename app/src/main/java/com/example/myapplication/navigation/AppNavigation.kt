package com.example.myapplication.navigation

import android.graphics.ColorSpace.Model
import android.service.controls.Control
import android.view.View
import androidx.compose.runtime.Composable

@Composable
fun AppNavHost(
    navController: NavHostController,
    mainViewModel: MainViewModel
){

    NavHost(
        navController: navController,
        startDestinacion = Screen.Home.route
    ){

    }
}