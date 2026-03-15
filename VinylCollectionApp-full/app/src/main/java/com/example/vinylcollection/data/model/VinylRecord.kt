package com.example.vinylcollection.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "records")
data class VinylRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val artist: String,
    val album: String,
    val year: Int? = null,
    val genre: String = "",
    val barcode: String = "",
    val ocrText: String = "",
    val discogsId: Int? = null,
    val discogsTitle: String = "",
    val estimatedMin: Double? = null,
    val estimatedMedian: Double? = null,
    val estimatedMax: Double? = null,
    val notes: String = "",
    val isFavorite: Boolean = false
)
