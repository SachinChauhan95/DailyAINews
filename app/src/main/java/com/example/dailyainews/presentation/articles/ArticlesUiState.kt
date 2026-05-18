package com.example.dailyainews.presentation.articles

import com.example.dailyainews.presentation.model.ArticleData

sealed interface ArticlesUiState {
    data object Loading : ArticlesUiState

    data class Success(val articles: List<ArticleData>) : ArticlesUiState

    data object Error : ArticlesUiState

    companion object {
        const val ERROR_MESSAGE = "something went wrong !!"
    }
}
