package org.news.aggregator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform