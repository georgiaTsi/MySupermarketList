package com.example.mysupermarketlist

import MainScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {

    private lateinit var databaseHelper: SupermarketDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        databaseHelper = SupermarketDatabaseHelper(this)

        setContent {
            MainScreen(databaseHelper)
        }
    }

    override fun onDestroy() {
        databaseHelper.dbHelper.close()
        super.onDestroy()
    }
}