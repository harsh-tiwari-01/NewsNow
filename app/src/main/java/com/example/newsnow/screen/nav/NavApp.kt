package com.example.newsnow.screen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newsnow.screen.DetailScreen
import com.example.newsnow.screen.HomeScreen
import com.example.newsnow.viewModels.NewsViewModels

@Composable
fun NavApp(viewModels: NewsViewModels) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.mainScreenRoutes){
        composable<Routes.mainScreenRoutes>{
            HomeScreen(viewModels, navController)
        }
        composable<Routes.DetailScreenRoute>{
             val data = it.toRoute<Routes.DetailScreenRoute>()
            DetailScreen(
                title = data.title,
                description = data.description,
                imageUrl = data.imageUrl,
                content = data.content,
                url = data.url


            )
        }
    }


}