package com.example.vinylcollection.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun MessageBar(message: String) {
    Text(
        text = message,
        color = MaterialTheme.colorScheme.primary
    )
}
