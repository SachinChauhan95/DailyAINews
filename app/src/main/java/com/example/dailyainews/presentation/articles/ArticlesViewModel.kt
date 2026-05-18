package com.example.dailyainews.presentation.articles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.articles.ArticleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ArticlesViewModel @Inject constructor(
    private val articleRepository: ArticleRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<ArticlesUiState>(ArticlesUiState.Loading)
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    init {
        loadArticles()
    }

    fun loadArticles(country: String = "us") {
        viewModelScope.launch {
            _uiState.update { ArticlesUiState.Loading }
            try {
                val articles = articleRepository.getArticles(country)
                _uiState.update {
                    if (articles.isEmpty()) {
                        ArticlesUiState.Empty
                    } else {
                        ArticlesUiState.Success(articles)
                    }
                }
            } catch (e: Exception) {
                Timber.e(e, "Failed to load articles")
                _uiState.update {
                    ArticlesUiState.Error(
                        message = e.message?.takeIf { it.isNotBlank() }
                            ?: "Unable to load articles. Please try again.",
                    )
                }
            }
        }
    }
}
