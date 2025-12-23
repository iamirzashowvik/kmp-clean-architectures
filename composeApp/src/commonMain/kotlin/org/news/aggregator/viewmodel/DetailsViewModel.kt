package org.news.aggregator.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.news.aggregator.contract.DetailsIntent
import org.news.aggregator.contract.DetailsState

class DetailsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DetailsState())
    val uiState: StateFlow<DetailsState> = _uiState.asStateFlow()

    fun handleIntent(intent: DetailsIntent) {
        when (intent) {
            is DetailsIntent.LoadDetails -> {
                // Logic to load details would go here
                _uiState.update { it.copy(newsId = intent.newsId) }
            }
        }
    }
}
