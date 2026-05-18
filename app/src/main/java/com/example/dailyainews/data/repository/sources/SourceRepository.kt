package com.example.dailyainews.data.repository.sources

import com.example.dailyainews.presentation.model.SourceData

interface SourceRepository {
    suspend fun getSources(): List<SourceData>
}
