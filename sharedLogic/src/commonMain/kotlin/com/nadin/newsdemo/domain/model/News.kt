package com.nadin.newsdemo.domain.model

import com.nadin.newsdemo.data.datasource.local.entity.NewsEntity

data class News(
    val id: Int? = null,
    val title: String,
    val description: String,
    val date: String,
    val imgUrl: String
)

fun News.toEntity() = NewsEntity(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.date,
    imgUrl = this.imgUrl
)