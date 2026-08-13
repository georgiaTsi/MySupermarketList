package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.viewmodel.ContactsViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ContactsScreen(viewModel: ContactsViewModel) {

    val contacts by viewModel.contacts.collectAsState()

    val right = contacts?.right ?: 0
    val left = contacts?.left ?: 0
    val date = contacts?.lastUpdatedDate ?: 0L

    var showDialog by remember { mutableStateOf(false) }
    var inputValue by remember { mutableStateOf("") }
    var editingLeft by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Contact Lenses", style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    // RIGHT
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Right", style = MaterialTheme.typography.labelMedium)
                        Button(
                            onClick = {
                                editingLeft = false
                                inputValue = right.toString()
                                showDialog = true
                            }
                        ) {
                            Text(
                                text = "$right",
                                style = MaterialTheme.typography.headlineLarge
                            )
                        }
                    }

                    // LEFT
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Left", style = MaterialTheme.typography.labelMedium)
                        Button(
                            onClick = {
                                editingLeft = true
                                inputValue = left.toString()
                                showDialog = true
                            }
                        ) {
                            Text(
                                text = "$left",
                                style = MaterialTheme.typography.headlineLarge
                            )
                        }
                    }
                }

                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = {
                            showDialog = false
                        },
                        title = {
                            Text(
                                if (editingLeft) "Edit Left"
                                else "Edit Right"
                            )
                        },
                        text = {
                            OutlinedTextField(
                                value = inputValue,
                                onValueChange = {
                                    if (it.all(Char::isDigit)) {
                                        inputValue = it
                                    }
                                },
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Number
                                ),
                                singleLine = true
                            )
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    inputValue.toLongOrNull()?.let { value ->
                                        if (editingLeft) {
                                            viewModel.updateLeft(value)
                                        } else {
                                            viewModel.updateRight(value)
                                        }
                                    }

                                    showDialog = false
                                }
                            ) {
                                Text("Save")
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = {
                                    showDialog = false
                                }
                            ) {
                                Text("Cancel")
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Last update: ${formatDate(date)}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.updateContacts() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Update")
        }
    }
}

fun formatDate(date: Long): String {
    if (date == 0L) return "-"

    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return sdf.format(Date(date))
}
