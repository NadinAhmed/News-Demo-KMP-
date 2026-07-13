package com.nadin.newsdemo.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.nadin.newsdemo.data.datasource.local.entity.NewsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news")
    fun getNews(): Flow<List<NewsEntity>>

    @Insert
    suspend fun insertNews(news: NewsEntity)

    @Query("DELETE FROM news WHERE id = :articleId")
    suspend fun deleteNews(articleId: Int)
}