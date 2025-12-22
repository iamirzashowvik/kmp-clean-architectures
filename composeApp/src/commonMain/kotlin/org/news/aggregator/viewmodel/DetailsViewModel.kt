package org.news.aggregator.viewmodel

import androidx.lifecycle.ViewModel
import org.news.aggregator.model.NewsItem

class DetailsViewModel : ViewModel() {
    // Currently logic-less as we pass data, but ready for expansion
    fun getNewsDetails(newsId: String): NewsItem? {
        // Placeholder for potentially fetching details by ID if not passed
        return null 
    }
}
