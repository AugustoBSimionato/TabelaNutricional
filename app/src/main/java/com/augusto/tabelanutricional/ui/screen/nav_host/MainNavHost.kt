package com.augusto.tabelanutricional.ui.screen.nav_host

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.augusto.tabelanutricional.core.navigation.UIRoute
import com.augusto.tabelanutricional.data.model.mock.mockHealthyRecipes
import com.augusto.tabelanutricional.ui.screen.healthy_recipe_details.HealthyRecipeDetailsScreen
import com.augusto.tabelanutricional.ui.screen.home.HomeScreen

@Composable
fun MainNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(modifier = modifier, navController = navController, startDestination = UIRoute.Home) {
        composable<UIRoute.Home> {
            HomeScreen(
                onNavigateToDetails = { selectedHealthyRecipeId ->
                    navController.navigate(
                        UIRoute.HealthRecipeDetails(
                            healthyRecipeId = selectedHealthyRecipeId
                        )
                    )
                },
            )
        }

        composable<UIRoute.HealthRecipeDetails> { navBackStackEntry ->
            val healthyRecipeId = navBackStackEntry.arguments?.getString("healthyRecipeId")
            healthyRecipeId?.let {
                val healthyRecipe =
                    mockHealthyRecipes.find { healthyRecipe -> healthyRecipeId == healthyRecipe.id.toString() }
                if(healthyRecipe == null)  return@composable

                HealthyRecipeDetailsScreen(
                    healthyRecipe = healthyRecipe,
                    onNavigateBack = { navController.popBackStack() },
                    onClickFavorite = {}
                )
            }
        }
    }
}