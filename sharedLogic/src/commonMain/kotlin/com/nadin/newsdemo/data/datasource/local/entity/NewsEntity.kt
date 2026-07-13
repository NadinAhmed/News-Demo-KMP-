package com.nadin.newsdemo.data.datasource.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nadin.newsdemo.domain.model.News

@Entity(tableName = "news")
data class NewsEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val description: String,
    val date: String,
    val imgUrl: String
)

fun NewsEntity.toDomainModel() = News(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.date,
    imgUrl = this.imgUrl
)