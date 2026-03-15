package com.example.vinylcollection.ui.screens.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vinylcollection.ui.components.MessageBar
import com.example.vinylcollection.ui.viewmodel.VinylViewModel

@Composable
fun AddRecordScreen(
    viewModel: VinylViewModel,
    innerPadding: PaddingValues
) {
    val uiState by viewModel.uiState.collectAsState()
    var artist by remember { mutableStateOf("") }
    var album by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    LaunchedEffect(uiState.discogsMatch) {
        uiState.discogsMatch?.let {
            if (artist.isBlank() && " - " in it.title) {
                val parts = it.title.split(" - ", limit = 2)
                artist = parts.firstOrNull().orEmpty()
                album = parts.getOrNull(1).orEmpty()
            } else if (album.isBlank()) {
                album = it.title
            }
            if (year.isBlank()) year = it.year?.toString().orEmpty()
            if (genre.isBlank()) genre = it.genre
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Добавление записи")
        uiState.message?.let { MessageBar(it) }

        Card(modifier = Modifier.padding(vertical = 4.dp)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Интеграция с Discogs")
                Text("Штрихкод: ${uiState.barcode.ifBlank { "не получен" }}")
                Text("OCR: ${uiState.ocrText.ifBlank { "нет текста" }}")
                Button(onClick = { viewModel.searchDiscogsByBarcode() }) { Text("Поиск по штрихкоду") }
                Button(onClick = { viewModel.searchDiscogsByText() }) { Text("Поиск по OCR тексту") }
                if (uiState.isLoading) CircularProgressIndicator()
                uiState.discogsMatch?.let { match ->
                    Text("Найдено: ${match.title}")
                    Text("Год: ${match.year ?: "—"}")
                    Text("Жанр: ${match.genre.ifBlank { "—" }}")
                    Text("Оценка median: ${match.median?.let { "$" + "%.2f".format(it) } ?: "—"}")
                }
            }
        }

        OutlinedTextField(value = artist, onValueChange = { artist = it }, label = { Text("Artist") })
        OutlinedTextField(value = album, onValueChange = { album = it }, label = { Text("Album") })
        OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year") })
        OutlinedTextField(value = genre, onValueChange = { genre = it }, label = { Text("Genre") })
        OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Notes") })

        Button(
            onClick = {
                if (artist.isNotBlank() && album.isNotBlank()) {
                    viewModel.addRecord(
                        artist = artist,
                        album = album,
                        year = year.toIntOrNull(),
                        genre = genre,
                        notes = notes
                    )
                    artist = ""
                    album = ""
                    year = ""
                    genre = ""
                    notes = ""
                }
            }
        ) {
            Text("Сохранить в базу")
        }
    }
}
