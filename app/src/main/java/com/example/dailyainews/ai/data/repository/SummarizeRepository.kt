package com.example.dailyainews.ai.data.repository

import com.example.dailyainews.ai.data.remote.SummarizeApi
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SummarizeRepository @Inject constructor(
    private val api: SummarizeApi
) {
    suspend fun getSummarization(prompt: String): String {
        // MOCK DATA: Simulate network delay and return a fake summary
        delay(2000)
        
        return """
            • AI technology continues to evolve rapidly, impacting various sectors of the global economy.
            • New developments in large language models are enabling more natural and context-aware interactions.
            • Industry leaders emphasize the importance of ethical AI deployment and robust safety frameworks.
            • Companies are increasingly integrating AI tools to optimize workflows and enhance productivity.
            • Research suggests that AI-driven automation will create new opportunities in the job market while transforming traditional roles.
        """.trimIndent()

        /* 
        // Real API call (Uncomment when OpenAI credits are available)
        val request = SummarizeRequest(
            messages = listOf(AiMessageDto(role = "user", content = prompt))
        )
        val response = api.getSummarization(request)
        return response.choices.firstOrNull()?.message?.content ?: "No response from AI"
        */
    }
}
