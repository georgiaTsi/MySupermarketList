package com.example.mysupermarketlist.data.repository

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FoodRecipesRepository(private val context: Context) {

    fun loadRecipes(): List<Recipe> {
        val json = context.assets.open("recipes.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<RecipeRaw>>() {}.type
        val rawRecipes: List<RecipeRaw> = Gson().fromJson(json, type)

        return rawRecipes.map { raw ->
            Recipe(
                title = raw.title,
                subtitle = raw.subtitle,
                ingredients = raw.ingredients,
                steps = raw.steps.map { StepItem(it) } // ✅ εδώ
            )
        }
    }

}

data class Recipe(
    val title: String,
    val subtitle: String? = null,
    val ingredients: List<String>,
    val steps: List<StepItem>
)

class StepItem(
    val text: String,
    isChecked: Boolean = false
) {
    var isChecked by mutableStateOf(isChecked)
}

data class RecipeRaw(
    val title: String,
    val subtitle: String?,
    val ingredients: List<String>,
    val steps: List<String>
)
