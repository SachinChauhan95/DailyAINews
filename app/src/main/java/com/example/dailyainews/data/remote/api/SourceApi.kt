package com.example.dailyainews.data.remote.api

import com.example.dailyainews.BuildConfig
import com.example.dailyainews.presentation.model.SourcesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SourceApi {

    @GET("v2/top-headlines/sources?category=business&apiKey=${BuildConfig.NEWS_API_KEY}")
    suspend fun getSources(
        @Query("apiKey") apiKey: String,
    ): SourcesResponse
}
