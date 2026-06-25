package com.example.mysupermarketlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mysupermarketlist.data.local.SupermarketDatabaseHelper
import com.example.mysupermarketlist.navigation.AppNavigation

class MainActivity : ComponentActivity() {

    private lateinit var databaseHelper: SupermarketDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        databaseHelper = SupermarketDatabaseHelper(this)

        setContent {
            AppNavigation()
        }
    }

    override fun onDestroy() {
        databaseHelper.dbHelper.close()
        super.onDestroy()
    }
}

sealed class Screen(val route: String) {
    data object Main : Screen("main")
    data object Food : Screen("food")
    data object Supermarket : Screen("supermarket")
    data object FoodDetail : Screen("food_detail/{title}") {
        fun createRoute(title: String): String {
            return "food_detail/$title"
        }
    }
    data object ToDo : Screen("to_do")
    data object Links : Screen("links")
    data object Contacts : Screen("contacts")
    data object List : Screen("list")
}