package com.example.dailyainews.ai.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.ai.data.repository.SummarizeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SummarizeViewModel @Inject constructor(
    private val repository: SummarizeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SummarizeUiState>(SummarizeUiState.Idle)
    val uiState: StateFlow<SummarizeUiState> = _uiState
    
    private var lastProcessedContent: String? = null

    fun summarizeNews(newsContent: String) {
        // Prevent empty content, redundant calls with same content, or overlapping requests
        if (newsContent.isBlank() || 
            newsContent == lastProcessedContent || 
            _uiState.value is SummarizeUiState.Loading
        ) return
        
        lastProcessedContent = newsContent
        
        viewModelScope.launch {
            _uiState.value = SummarizeUiState.Loading
            try {
                val prompt = "Please summarize the following news articles in a concise way with bullet points. Focus on the most important highlights: \n\n$newsContent"
                val response = repository.getSummarization(prompt)
                _uiState.value = SummarizeUiState.Success(response)
            } catch (e: Exception) {
                lastProcessedContent = null // Reset so user can retry
                _uiState.value = SummarizeUiState.Error(e.localizedMessage ?: "Unknown Error")
            }
        }
    }
}

sealed class SummarizeUiState {
    data object Idle : SummarizeUiState()
    data object Loading : SummarizeUiState()
    data class Success(val message: String) : SummarizeUiState()
    data class Error(val error: String) : SummarizeUiState()
}
