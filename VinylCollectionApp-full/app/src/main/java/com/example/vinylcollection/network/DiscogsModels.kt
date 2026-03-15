package com.example.vinylcollection.network

import com.squareup.moshi.Json

data class DiscogsSearchResponse(
    val results: List<DiscogsResult> = emptyList()
)

data class DiscogsResult(
    val id: Int,
    val title: String = "",
    val year: Int? = null,
    val genre: List<String> = emptyList(),
    val barcode: List<String> = emptyList(),
    @Json(name = "resource_url") val resourceUrl: String = "",
)

data class DiscogsPriceResponse(
    @Json(name = "lowest_price") val lowestPrice: Double? = null,
    @Json(name = "median") val median: Double? = null,
    @Json(name = "highest_price") val highestPrice: Double? = null
)
