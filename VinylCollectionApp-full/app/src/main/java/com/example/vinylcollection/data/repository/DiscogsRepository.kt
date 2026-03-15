package com.example.vinylcollection.data.repository

import com.example.vinylcollection.network.DiscogsApiService
import com.example.vinylcollection.network.DiscogsResult

data class DiscogsMatch(
    val releaseId: Int,
    val title: String,
    val year: Int?,
    val genre: String,
    val min: Double?,
    val median: Double?,
    val max: Double?
)

class DiscogsRepository(
    private val api: DiscogsApiService,
    private val token: String
) {
    private fun authHeader(): String = "Discogs token=$token"

    suspend fun searchByBarcode(barcode: String): DiscogsMatch? {
        if (token.isBlank() || barcode.isBlank()) return null
        val result = api.searchReleases(authorization = authHeader(), barcode = barcode).results.firstOrNull() ?: return null
        return enrich(result)
    }

    suspend fun searchByText(query: String): DiscogsMatch? {
        if (token.isBlank() || query.isBlank()) return null
        val result = api.searchReleases(authorization = authHeader(), query = query).results.firstOrNull() ?: return null
        return enrich(result)
    }

    private suspend fun enrich(result: DiscogsResult): DiscogsMatch {
        val stats = api.getPriceStats(result.id, authorization = authHeader())
        return DiscogsMatch(
            releaseId = result.id,
            title = result.title,
            year = result.year,
            genre = result.genre.joinToString(),
            min = stats.lowestPrice,
            median = stats.median,
            max = stats.highestPrice
        )
    }
}
