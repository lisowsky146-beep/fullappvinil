package com.example.vinylcollection.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.vinylcollection.data.model.VinylRecord
import com.example.vinylcollection.data.repository.DiscogsMatch
import com.example.vinylcollection.data.repository.DiscogsRepository
import com.example.vinylcollection.data.repository.VinylRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class UiState(
    val barcode: String = "",
    val ocrText: String = "",
    val discogsMatch: DiscogsMatch? = null,
    val message: String? = null,
    val isLoading: Boolean = false
)

class VinylViewModel(
    private val vinylRepository: VinylRepository,
    private val discogsRepository: DiscogsRepository
) : ViewModel() {

    val records = vinylRepository.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun setBarcode(value: String) {
        _uiState.value = _uiState.value.copy(barcode = value, message = null)
    }

    fun setOcrText(value: String) {
        _uiState.value = _uiState.value.copy(ocrText = value, message = null)
    }

    fun clearTransient() {
        _uiState.value = _uiState.value.copy(message = null, discogsMatch = null)
    }

    fun searchDiscogsByBarcode() {
        val code = uiState.value.barcode
        if (code.isBlank()) {
            _uiState.value = _uiState.value.copy(message = "Сначала получи штрихкод.")
            return
        }
        searchDiscogsInternal("barcode", code)
    }

    fun searchDiscogsByText() {
        val text = uiState.value.ocrText
        if (text.isBlank()) {
            _uiState.value = _uiState.value.copy(message = "Сначала распознай текст с обложки.")
            return
        }
        searchDiscogsInternal("text", text)
    }

    private fun searchDiscogsInternal(mode: String, value: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            val match = runCatching {
                if (mode == "barcode") {
                    discogsRepository.searchByBarcode(value)
                } else {
                    discogsRepository.searchByText(value)
                }
            }.getOrNull()

            _uiState.value = if (match != null) {
                _uiState.value.copy(
                    isLoading = false,
                    discogsMatch = match,
                    message = "Релиз найден в Discogs."
                )
            } else {
                _uiState.value.copy(
                    isLoading = false,
                    discogsMatch = null,
                    message = "Ничего не найдено. Проверь токен Discogs и запрос."
                )
            }
        }
    }

    fun addRecord(
        artist: String,
        album: String,
        year: Int?,
        genre: String,
        notes: String
    ) {
        val match = uiState.value.discogsMatch
        viewModelScope.launch {
            vinylRepository.insert(
                VinylRecord(
                    artist = artist,
                    album = album,
                    year = year ?: match?.year,
                    genre = if (genre.isBlank()) match?.genre.orEmpty() else genre,
                    barcode = uiState.value.barcode,
                    ocrText = uiState.value.ocrText,
                    discogsId = match?.releaseId,
                    discogsTitle = match?.title.orEmpty(),
                    estimatedMin = match?.min,
                    estimatedMedian = match?.median,
                    estimatedMax = match?.max,
                    notes = notes
                )
            )
            _uiState.value = UiState(message = "Пластинка добавлена в коллекцию.")
        }
    }

    fun deleteRecord(record: VinylRecord) {
        viewModelScope.launch { vinylRepository.delete(record) }
    }

    fun toggleFavorite(record: VinylRecord) {
        viewModelScope.launch {
            vinylRepository.update(record.copy(isFavorite = !record.isFavorite))
        }
    }
}

class VinylViewModelFactory(
    private val vinylRepository: VinylRepository,
    private val discogsRepository: DiscogsRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return VinylViewModel(vinylRepository, discogsRepository) as T
    }
}
