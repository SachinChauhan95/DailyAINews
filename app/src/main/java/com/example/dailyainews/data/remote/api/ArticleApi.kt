package com.example.dailyainews.data.remote.api

import com.example.dailyainews.presentation.model.ArticlesResponse
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.dailyainews.BuildConfig

interface ArticleApi {

    @GET("v2/top-headlines?country=us&category=business&apiKey=${BuildConfig.NEWS_API_KEY}")
    suspend fun getTopHeadlines(
        @Query("country") country: String,
        @Query("apiKey") apiKey: String,
    ): ArticlesResponse
}
