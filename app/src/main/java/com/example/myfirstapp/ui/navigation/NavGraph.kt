package com.example.myfirstapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirstapp.ui.screens.DetailScreen
import com.example.myfirstapp.ui.screens.HomeScreen
import com.example.myfirstapp.viewmodel.MainViewModel

/**
 * Defines the navigation graph for the app.
 * Two destinations are provided:
 *  - "home" – shows the list of categories
 *  - "detail/{category}" – shows todos for a selected category
 */
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(
                viewModel = mainViewModel,
                onCategorySelected = { category ->
                    navController.navigate("detail/${category}")
                }
            )
        }
        composable(
            route = "detail/{category}",
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            DetailScreen(
                category = category,
                viewModel = mainViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
