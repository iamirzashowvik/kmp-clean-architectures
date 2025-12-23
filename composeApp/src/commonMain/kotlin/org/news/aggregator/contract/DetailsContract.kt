package org.news.aggregator.contract

import org.news.aggregator.model.NewsItem

data class DetailsState(
    val newsId: String? = null,
    val newsItem: NewsItem? = null
)

sealed class DetailsIntent {
    data class LoadDetails(val newsId: String) : DetailsIntent()
}
