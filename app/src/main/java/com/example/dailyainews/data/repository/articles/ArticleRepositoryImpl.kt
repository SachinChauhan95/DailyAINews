package com.example.dailyainews.data.repository.articles

import com.example.dailyainews.data.remote.api.ArticleApi
import com.example.dailyainews.presentation.model.ArticleData
import javax.inject.Inject
import javax.inject.Named

class ArticleRepositoryImpl @Inject constructor(
    private val articleApi: ArticleApi,
    @Named("newsApiKey") private val apiKey: String,
) : ArticleRepository {

    override suspend fun getArticles(country: String): List<ArticleData> {
        if (apiKey.isBlank()) {
            throw IllegalStateException("Missing API key")
        }
        val response = articleApi.getTopHeadlines(country = country, apiKey = apiKey)
        if (response.status != "ok") {
            throw IllegalStateException("News API returned status: ${response.status}")
        }
        return response.articles
    }
}
