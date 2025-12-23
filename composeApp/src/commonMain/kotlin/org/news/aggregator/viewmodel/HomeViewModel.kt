package org.news.aggregator.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.news.aggregator.contract.HomeIntent
import org.news.aggregator.contract.HomeState
import org.news.aggregator.repository.NewsRepository

class HomeViewModel : ViewModel() {
    private val repository = NewsRepository()
    private val _uiState = MutableStateFlow(HomeState())
    val uiState: StateFlow<HomeState> = _uiState.asStateFlow()

    init {
        handleIntent(HomeIntent.LoadNews)
    }

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadNews -> fetchNews()
            is HomeIntent.SelectNews -> selectNews(intent)
        }
    }

    private fun selectNews(intent: HomeIntent.SelectNews) {
        _uiState.update { it.copy(selectedNews = intent.newsItem) }
    }

    private fun fetchNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val news = repository.getNews()
                _uiState.update { 
                    it.copy(
                        newsList = news, 
                        isLoading = false
                    ) 
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message
                    ) 
                }
            }
        }
    }
}
