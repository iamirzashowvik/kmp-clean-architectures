package org.news.aggregator.repository

import io.ktor.client.call.body
import io.ktor.client.request.get
import org.news.aggregator.model.NewsItem
import org.news.aggregator.network.NetworkClient

class NewsRepository {
    private val client = NetworkClient.client
    private val baseUrl = "https://dailymetroserver-production.up.railway.app"

    suspend fun getNews(): List<NewsItem> {
        return try {
            val response = client.get("$baseUrl/news").body<List<NewsItem>>()
            println("NewsRepository: Fetched ${response.size} items")
            response
        } catch (e: Exception) {
            println("NewsRepository: Error fetching news: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }
}
