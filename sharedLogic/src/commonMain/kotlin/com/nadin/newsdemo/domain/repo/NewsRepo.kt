package com.nadin.newsdemo.domain.repo

import com.nadin.newsdemo.domain.model.News
import kotlinx.coroutines.flow.Flow

interface NewsRepo {
    suspend fun getNews(): List<News>
    suspend fun addNewsToFavorites(news: News)
    suspend fun removeNewsFromFavorites(news: News)
    fun getFavoriteNews(): Flow<List<News>>
}