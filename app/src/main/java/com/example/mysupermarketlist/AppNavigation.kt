package com.example.mysupermarketlist

import SupermarketListScreen
import MainScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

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

//        composable("food") {
//            FoodScreen()
//        }

        composable("supermarket") {
            val viewModel: SupermarketListViewModel = viewModel(factory = factory)

            SupermarketListScreen(viewModel)
        }
    }
}