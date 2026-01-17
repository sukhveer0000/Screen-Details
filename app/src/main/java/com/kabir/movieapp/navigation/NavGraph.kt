package com.kabir.movieapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.kabir.movieapp.screens.DetailsScreen
import com.kabir.movieapp.screens.MoviesScreen

@Composable
fun Nav(navController: NavHostController) {
    NavHost(navController, startDestination = "Movies"){
        composable(route = "Movies"){
            MoviesScreen(navController)
        }
        composable(route = "Details?id={id}",
            arguments = listOf(
                navArgument(name =  "id"){
                    type = NavType.IntType
                }
            )){ backstackEntry ->
            DetailsScreen(id = backstackEntry.arguments!!.getInt("id"))
        }
    }
}