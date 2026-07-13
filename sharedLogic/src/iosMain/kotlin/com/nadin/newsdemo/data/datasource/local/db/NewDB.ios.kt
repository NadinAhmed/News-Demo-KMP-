package com.nadin.newsdemo.data.datasource.local.db

import androidx.room.Room
import androidx.room.RoomDatabase
import platform.Foundation.NSHomeDirectory
actual fun getDatabaseBuilder(): RoomDatabase.Builder<NewsDB> {
    val dbFilePath = NSHomeDirectory() + "/${NewsDB.DB_NAME}"
    return Room.databaseBuilder<NewsDB>(
        name = dbFilePath
    )
}
