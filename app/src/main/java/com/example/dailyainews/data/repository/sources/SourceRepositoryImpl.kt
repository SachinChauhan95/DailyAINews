package com.example.dailyainews.data.repository.sources

import com.example.dailyainews.data.remote.api.SourceApi
import com.example.dailyainews.presentation.model.SourceData
import javax.inject.Inject
import javax.inject.Named

class SourceRepositoryImpl @Inject constructor(
    private val sourceApi: SourceApi,
    @Named("newsApiKey") private val apiKey: String,
) : SourceRepository {

    override suspend fun getSources(): List<SourceData> {
        if (apiKey.isBlank()) {
            throw IllegalStateException("Missing API key")
        }
        val response = sourceApi.getSources(apiKey = apiKey)
        if (response.status != "ok") {
            throw IllegalStateException("News API returned status: ${response.status}")
        }
        return response.sources
    }
}
