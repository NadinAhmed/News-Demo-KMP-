package com.nadin.newsdemo.data.datasource.local.db

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
actual fun getDatabaseBuilder(): RoomDatabase.Builder<NewsDB> {
    val context = org.koin.core.context.GlobalContext.get().get<Context>()
    val dbFile = context.getDatabasePath(NewsDB.DB_NAME)
    return Room.databaseBuilder(
        context = context,
        name = dbFile.absolutePath,
        klass = NewsDB::class.java
    )
}
