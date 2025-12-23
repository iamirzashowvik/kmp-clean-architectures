package org.news.aggregator.contract

import org.news.aggregator.model.NewsItem

data class HomeState(
    val newsList: List<NewsItem> = emptyList(),
    val selectedNews: NewsItem? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class HomeIntent {
    data object LoadNews : HomeIntent()
    data class SelectNews(val newsItem: NewsItem) : HomeIntent()
}
