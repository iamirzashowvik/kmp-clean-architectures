package org.news.aggregator.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.news.aggregator.model.NewsItem
import org.news.aggregator.repository.NewsRepository

class HomeController : ViewModel() {
    private val repository = NewsRepository()
    private val _news = MutableStateFlow<List<NewsItem>>(emptyList())
    val news: StateFlow<List<NewsItem>> = _news.asStateFlow()

    private val _selectedNews = MutableStateFlow<NewsItem?>(null)
    val selectedNews: StateFlow<NewsItem?> = _selectedNews.asStateFlow()

    init {
        fetchNews()
    }

    fun selectNews(newsItem: NewsItem) {
        _selectedNews.value = newsItem
    }

    private fun fetchNews() {
        viewModelScope.launch {
            _news.value = repository.getNews()
        }
    }
}
