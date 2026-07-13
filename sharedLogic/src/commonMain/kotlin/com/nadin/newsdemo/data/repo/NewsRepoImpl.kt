package com.nadin.newsdemo.data.repo

import com.nadin.newsdemo.data.DI.datasource.remote.toDomainModel
import com.nadin.newsdemo.data.datasource.local.dao.NewsDao
import com.nadin.newsdemo.data.datasource.local.entity.toDomainModel
import com.nadin.newsdemo.data.service.NewsService
import com.nadin.newsdemo.domain.model.News
import com.nadin.newsdemo.domain.model.toEntity
import com.nadin.newsdemo.domain.repo.NewsRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NewsRepoImpl(
    private val service: NewsService,
    private val dao: NewsDao
): NewsRepo {

    override suspend fun getNews(): List<News> {
        return service.getNews().map { it.toDomainModel() }
    }

    override suspend fun addNewsToFavorites(news: News) {
        return dao.insertNews(news.toEntity())
    }

    override suspend fun removeNewsFromFavorites(news: News) {
        news.id?.let { dao.deleteNews(it) }
    }

    override fun getFavoriteNews(): Flow<List<News>> {
        return dao.getNews().map { list ->
            list.map { it.toDomainModel() }
        }
    }
}