package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mysupermarketlist.data.model.Recipe
import com.example.mysupermarketlist.data.model.StepItem
import com.example.mysupermarketlist.viewmodel.FoodRecipesViewModel

@Composable
fun FoodDetailScreen(
    recipe: Recipe,
    viewModel: FoodRecipesViewModel
) {
    FoodDetailContent(
        recipe = recipe,
        onStepChecked = { step: StepItem ->
            viewModel.toggleStep(step)
        }
    )
}

@Composable
private fun FoodDetailContent(
    recipe: Recipe,
    onStepChecked: (StepItem) -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Header
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = recipe.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            recipe.subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Ingredients
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Text(
                    text = "Υλικά",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                recipe.ingredients.forEach { ingredient ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = ingredient,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }

        // Steps
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Εκτέλεση",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                recipe.steps.forEach { step ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                onStepChecked(step)
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.Top
                    ) {

                        Checkbox(
                            checked = step.isChecked,
                            onCheckedChange = {
                                onStepChecked(step)
                            }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = step.text,
                            modifier = Modifier.padding(top = 10.dp),
                            style = MaterialTheme.typography.bodyLarge,
                            textDecoration = if (step.isChecked) {
                                TextDecoration.LineThrough
                            } else {
                                TextDecoration.None
                            },
                            color = if (step.isChecked) {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 390,
    heightDp = 844
)
@Composable
private fun FoodDetailScreenPreview() {

    val previewRecipe = Recipe(
        title = "Μακαρόνια με σάλτσα ντομάτας",
        subtitle = "Ένα εύκολο και γρήγορο καθημερινό φαγητό",
        ingredients = listOf(
            "400γρ. μακαρόνια",
            "500γρ. ντομάτα τριμμένη",
            "1 κρεμμύδι",
            "2 σκελίδες σκόρδο",
            "2 κ.σ. ελαιόλαδο",
            "Αλάτι και πιπέρι"
        ),
        steps = listOf(
            StepItem(
                text = "Βράζουμε τα μακαρόνια σύμφωνα με τις οδηγίες της συσκευασίας.",
                isChecked = true
            ),
            StepItem(
                text = "Σοτάρουμε το κρεμμύδι και το σκόρδο σε ελαιόλαδο.",
                isChecked = true
            ),
            StepItem(
                text = "Προσθέτουμε την ντομάτα και αφήνουμε τη σάλτσα να σιγοβράσει.",
                isChecked = false
            ),
            StepItem(
                text = "Σουρώνουμε τα μακαρόνια και τα ανακατεύουμε με τη σάλτσα.",
                isChecked = false
            )
        )
    )

    MaterialTheme {
        FoodDetailContent(
            recipe = previewRecipe,
            onStepChecked = {}
        )
    }
}