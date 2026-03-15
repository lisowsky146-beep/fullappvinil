package com.example.vinylcollection.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vinylcollection.data.model.VinylRecord

@Composable
fun RecordCard(
    record: VinylRecord,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("${record.artist} — ${record.album}", style = MaterialTheme.typography.titleMedium)
                    Text("Год: ${record.year ?: "—"}", style = MaterialTheme.typography.bodyMedium)
                    if (record.genre.isNotBlank()) Text("Жанр: ${record.genre}")
                    if (record.barcode.isNotBlank()) Text("Штрихкод: ${record.barcode}")
                    if (record.discogsTitle.isNotBlank()) Text("Discogs: ${record.discogsTitle}")
                    val median = record.estimatedMedian
                    if (median != null) Text("Оценка: $${"%.2f".format(median)}")
                }
                Row {
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (record.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Default.Delete, contentDescription = null)
                    }
                }
            }
        }
    }
}
