package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(
    onFoodClick: () -> Unit,
    onSupermarketClick: () -> Unit,
    onToDoClick: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onFoodClick() },
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(modifier = Modifier.padding(32.dp)) {
                Text("Food", fontSize = 20.sp)
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onSupermarketClick() },
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(modifier = Modifier.padding(32.dp)) {
                Text("Supermarket", fontSize = 20.sp)
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToDoClick() },
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(modifier = Modifier.padding(32.dp)) {
                Text("To Do", fontSize = 20.sp)
            }
        }
    }
}