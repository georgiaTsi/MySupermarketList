package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mysupermarketlist.data.model.Recipe
import com.example.mysupermarketlist.viewmodel.FoodRecipesViewModel

@Composable
fun FoodDetailScreen(recipe: Recipe, viewModel: FoodRecipesViewModel) {

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {

        Text(recipe.title, fontSize = 24.sp)

        recipe.subtitle?.let {
            Text(
                text = it,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ ΥΛΙΚΑ
        Text("Υλικά:", fontSize = 18.sp)

        recipe.ingredients.forEach {
            Text("• $it")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ ΒΗΜΑΤΑ
        Text("Βήματα:", fontSize = 18.sp)

        recipe.steps.forEach { step ->
            Row(verticalAlignment = Alignment.CenterVertically) {

                Checkbox(
                    checked = step.isChecked,
                    onCheckedChange = {
                        viewModel.toggleStep(step)
                    }
                )

                Text(
                    step.text,
                    textDecoration = if (step.isChecked)
                        TextDecoration.LineThrough
                    else TextDecoration.None
                )
            }
        }
    }
}
