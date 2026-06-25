package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.R
import com.example.mysupermarketlist.ui.components.IconCard

@Composable
fun MainScreen(
    onFoodClick: () -> Unit,
    onSupermarketClick: () -> Unit,
    onToDoClick: () -> Unit,
    onLinkClick:() -> Unit,
    onContactsClick:() -> Unit,
    onListClick:() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconCard(
                painter = painterResource(R.drawable.ic_food),
                onClick = onFoodClick,
                modifier = Modifier.weight(1f)
            )

            IconCard(
                painter = painterResource(R.drawable.ic_supermarket),
                onClick = onSupermarketClick,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconCard(
                painter = painterResource(R.drawable.ic_todo),
                onClick = onToDoClick,
                modifier = Modifier.weight(1f)
            )

            IconCard(
                painter = painterResource(R.drawable.ic_links),
                onClick = onLinkClick,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconCard(
                painter = painterResource(R.drawable.ic_contacts),
                onClick = onContactsClick,
                modifier = Modifier.weight(1f)
            )

            IconCard(
                painter = painterResource(R.drawable.ic_list),
                onClick = onListClick,
                modifier = Modifier.weight(1f)
            )

//            Spacer(
//                modifier = Modifier.weight(1f)
//            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MaterialTheme {
        MainScreen(
            onFoodClick = {},
            onSupermarketClick = {},
            onToDoClick = {},
            onLinkClick = {},
            onContactsClick = {},
            onListClick = {}
        )
    }
}
