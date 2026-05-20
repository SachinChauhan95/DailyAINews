package com.example.dailyainews.ai.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SummarizeRequest(
    @Json(name = "model") val model: String = "gpt-4o-mini", // Updated to a faster, cheaper model
    @Json(name = "messages") val messages: List<AiMessageDto>
)

@JsonClass(generateAdapter = true)
data class AiMessageDto(
    @Json(name = "role") val role: String,
    @Json(name = "content") val content: String
)

@JsonClass(generateAdapter = true)
data class SummarizeResponse(
    @Json(name = "choices") val choices: List<AiChoiceDto>
)

@JsonClass(generateAdapter = true)
data class AiChoiceDto(
    @Json(name = "message") val message: AiMessageDto
)
