package org.news.aggregator.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsItem(
    @SerialName("_id") val id: String,
    val newsId: String,
    val isReady: Boolean,
    val titleBng: String,
    val subtitleBng: String,
    val newsType: String,
    val url: String,
    val img: String,
    val ogImg: String,
    val createdAt: String,
    val updatedAt: String
)
