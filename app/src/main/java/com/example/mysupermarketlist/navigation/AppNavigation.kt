package com.example.mysupermarketlist.navigation

import com.example.mysupermarketlist.ui.screens.SupermarketListScreen
import com.example.mysupermarketlist.ui.screens.MainScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mysupermarketlist.data.local.SupermarketDatabaseHelper
import com.example.mysupermarketlist.data.repository.FoodRecipesRepository
import com.example.mysupermarketlist.data.repository.SupermarketListRepository
import com.example.mysupermarketlist.ui.screens.FoodDetailScreen
import com.example.mysupermarketlist.ui.screens.FoodScreen
import com.example.mysupermarketlist.viewmodel.FoodRecipesViewModel
import com.example.mysupermarketlist.viewmodel.FoodViewModelFactory
import com.example.mysupermarketlist.viewmodel.SupermarketListViewModel
import com.example.mysupermarketlist.viewmodel.SupermarketViewModelFactory

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val dbHelper = remember { SupermarketDatabaseHelper(context) }
    val repository = remember { SupermarketListRepository(dbHelper) }
    val factory = remember { SupermarketViewModelFactory(repository) }

    NavHost(navController = navController, startDestination = "main") {

        composable("main") {
            MainScreen(
                onFoodClick = { navController.navigate("food") },
                onSupermarketClick = { navController.navigate("supermarket") }
            )
        }

        composable("supermarket") {
            val viewModel: SupermarketListViewModel = viewModel(factory = factory)

            SupermarketListScreen(viewModel)
        }

        composable("food") {
            val context = LocalContext.current
            val repo = remember { FoodRecipesRepository(context) }
            val viewModel: FoodRecipesViewModel = viewModel(
                factory = FoodViewModelFactory(repo)
            )

            FoodScreen(viewModel) { recipeTitle ->
                navController.navigate("food_detail/$recipeTitle")
            }
        }

        composable("food_detail/{title}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title")

            val context = LocalContext.current
            val repo = remember { FoodRecipesRepository(context) }
            val viewModel: FoodRecipesViewModel = viewModel(
                factory = FoodViewModelFactory(repo)
            )

            val recipe = viewModel.recipes.find { it.title == title }

            recipe?.let { selectedRecipe ->
                FoodDetailScreen(
                    recipe = selectedRecipe,
                    viewModel = viewModel
                )
            }
        }
    }
}