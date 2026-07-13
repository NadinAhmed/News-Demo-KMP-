package com.nadin.newsdemo.presentation.Helpers

import com.nadin.newsdemo.domain.model.News

data class UiNews(
    val id: Int? = null,
    val title: String,
    val description: String,
    val imageUrl: String,
    val publishedAt: String,
    val isFavorite: Boolean = false
)

fun News.toUiModel(isFavorite: Boolean = false) = UiNews(
    id = this.id,
    title = this.title,
    description = this.description,
    imageUrl = this.imgUrl,
    publishedAt = this.date,
    isFavorite = isFavorite
)

fun UiNews.toDomainModel() = News(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.publishedAt,
    imgUrl = this.imageUrl
)