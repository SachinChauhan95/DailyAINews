package com.example.dailyainews.presentation.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ArticleData(
    val author: String?,
    val title: String,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String,
)
