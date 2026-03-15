package com.example.vinylcollection.ui.screens.collection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vinylcollection.ui.components.MessageBar
import com.example.vinylcollection.ui.components.RecordCard
import com.example.vinylcollection.ui.viewmodel.VinylViewModel

@Composable
fun CollectionScreen(
    viewModel: VinylViewModel,
    innerPadding: PaddingValues
) {
    val records by viewModel.records.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }

    val filtered = records.filter {
        query.isBlank() ||
            it.artist.contains(query, true) ||
            it.album.contains(query, true) ||
            it.genre.contains(query, true) ||
            it.barcode.contains(query, true) ||
            it.ocrText.contains(query, true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Коллекция")
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Поиск по коллекции") }
        )
        uiState.message?.let { MessageBar(it) }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filtered, key = { it.id }) { record ->
                RecordCard(
                    record = record,
                    onToggleFavorite = { viewModel.toggleFavorite(record) },
                    onDelete = { viewModel.deleteRecord(record) }
                )
            }
        }
    }
}
