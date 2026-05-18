package com.example.dailyainews.presentation.articles

import com.example.dailyainews.presentation.model.ArticleData

sealed interface ArticlesUiState {
    data object Loading : ArticlesUiState

    data class Success(val articles: List<ArticleData>) : ArticlesUiState

    data object Empty : ArticlesUiState

    data class Error(val message: String) : ArticlesUiState
}
