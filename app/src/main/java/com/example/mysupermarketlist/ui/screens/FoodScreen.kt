package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.viewmodel.FoodRecipesViewModel

@Composable
fun FoodScreen(
    viewModel: FoodRecipesViewModel,
    onRecipeClick: (String) -> Unit
) {
    val recipes = viewModel.recipes

    LazyColumn {
        items(recipes) { recipe ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { onRecipeClick(recipe.title) }
            ) {
                Text(
                    text = recipe.title,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}