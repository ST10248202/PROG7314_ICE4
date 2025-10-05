package com.fake.cheapsharkapp.network

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

// Model for the JSON response
data class GameDeal(
    val title: String,
    val normalPrice: String,
    val salePrice: String,
    val steamAppID: String?,
    val thumb: String // URL for game thumbnail
)

// Retrofit API interface
interface CheapSharkApi {
    @GET("deals")
    fun getDeals(
        @Query("storeID") storeID: Int = 1,  // Steam store
        @Query("pageSize") pageSize: Int = 10
    ): Call<List<GameDeal>>
}