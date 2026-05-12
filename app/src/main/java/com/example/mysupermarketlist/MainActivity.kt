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
    object Main : Screen("main")
    object Food : Screen("food")
    object Supermarket : Screen("supermarket")
    object FoodList : Screen("food_list")
    object FoodDetail : Screen("food_detail")
    object ToDo : Screen("to_do")
}