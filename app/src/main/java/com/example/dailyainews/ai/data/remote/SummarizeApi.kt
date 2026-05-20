package com.example.dailyainews.ai.data.remote

import com.example.dailyainews.ai.data.model.SummarizeRequest
import com.example.dailyainews.ai.data.model.SummarizeResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface SummarizeApi {
    @POST("chat/completions")
    suspend fun getSummarization(
        @Body request: SummarizeRequest
    ): SummarizeResponse
}
