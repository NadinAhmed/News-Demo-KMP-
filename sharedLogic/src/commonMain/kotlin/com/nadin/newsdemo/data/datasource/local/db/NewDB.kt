package com.nadin.newsdemo.data.datasource.local.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.nadin.newsdemo.data.datasource.local.dao.NewsDao
import com.nadin.newsdemo.data.datasource.local.entity.NewsEntity

@Database(entities = [NewsEntity::class], version = 1)
@ConstructedBy(NewsDatabaseConstructor::class)
abstract class NewsDB : RoomDatabase() {
    abstract val dao: NewsDao

    companion object {
        const val DB_NAME = "news_db"
    }
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object NewsDatabaseConstructor : RoomDatabaseConstructor<NewsDB> {
    override fun initialize(): NewsDB
}

expect fun getDatabaseBuilder(): RoomDatabase.Builder<NewsDB>