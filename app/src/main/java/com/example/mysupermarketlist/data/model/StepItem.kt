package com.example.mysupermarketlist.data.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class StepItem(
    val text: String,
    isChecked: Boolean = false
) {
    var isChecked by mutableStateOf(isChecked)
}