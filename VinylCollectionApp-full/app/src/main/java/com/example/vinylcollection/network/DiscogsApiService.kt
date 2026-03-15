package com.example.vinylcollection.network

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

interface DiscogsApiService {
    @GET("database/search")
    suspend fun searchReleases(
        @Header("Authorization") authorization: String,
        @Header("User-Agent") userAgent: String = "VinylCollectionApp/1.0",
        @Query("type") type: String = "release",
        @Query("barcode") barcode: String? = null,
        @Query("q") query: String? = null,
        @Query("per_page") perPage: Int = 10
    ): DiscogsSearchResponse

    @GET("marketplace/stats/{releaseId}")
    suspend fun getPriceStats(
        @Path("releaseId") releaseId: Int,
        @Header("Authorization") authorization: String,
        @Header("User-Agent") userAgent: String = "VinylCollectionApp/1.0",
        @Query("curr_abbr") currency: String = "USD"
    ): DiscogsPriceResponse
}
