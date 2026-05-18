package com.example.dailyainews.presentation.sources

import com.example.dailyainews.presentation.model.SourceData

sealed interface SourcesUiState {
    data object Loading : SourcesUiState

    data class Success(val sources: List<SourceData>) : SourcesUiState

    data object Error : SourcesUiState

    companion object {
        const val ERROR_MESSAGE = "something went wrong !!"
    }
}
