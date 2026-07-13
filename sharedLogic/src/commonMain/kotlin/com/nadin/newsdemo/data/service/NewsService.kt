package com.nadin.newsdemo.data.service

import com.nadin.newsdemo.data.DI.datasource.remote.NewsDto
import com.nadin.newsdemo.data.DI.datasource.remote.NewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class NewsService(private val httpClient: HttpClient) {
    private val url = "https://newsapi.org/v2/top-headlines"
    private val country = "us"
    private val category = "technology"
    private val apiKey = "d87989c72da34ebf95313a5c99220e39"

    suspend fun getNews(): List<NewsDto> {
        val result = httpClient.get(url) {
            parameter("country", country)
            parameter("category", category)
            parameter("apiKey", apiKey)
        }
        when (result.status.value) {
            in 200..299 -> {
                val response = result.body<NewsResponse>()
                return response.news
            }

            else -> {
                println("Error fetching news: ${result.status}")
                return emptyList()
            }
        }
    }
}