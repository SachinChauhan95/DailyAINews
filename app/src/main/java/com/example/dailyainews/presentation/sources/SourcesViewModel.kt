package com.example.dailyainews.presentation.sources

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.sources.SourceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class SourcesViewModel @Inject constructor(
    private val sourceRepository: SourceRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<SourcesUiState>(SourcesUiState.Loading)
    val uiState: StateFlow<SourcesUiState> = _uiState.asStateFlow()

    init {
        loadSources()
    }

    fun loadSources() {
        viewModelScope.launch {
            _uiState.update { SourcesUiState.Loading }
            try {
                val sources = sourceRepository.getSources()
                if (sources.isEmpty()) {
                    _uiState.update { SourcesUiState.Error }
                } else {
                    _uiState.update { SourcesUiState.Success(sources) }
                }
            } catch (e: Exception) {
                Timber.e(e, "Failed to load sources")
                _uiState.update { SourcesUiState.Error }
            }
        }
    }
}
