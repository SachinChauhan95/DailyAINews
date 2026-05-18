package com.example.dailyainews.data.repository.articles

import com.example.dailyainews.presentation.model.ArticleData

interface ArticleRepository {
    suspend fun getArticles(country: String = "us"): List<ArticleData>
}
