package com.nadin.newsdemo.data.DI.datasource.remote

import com.nadin.newsdemo.domain.model.News
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    @SerialName("status")
    val status: String?,
    @SerialName("totalResults")
    val results: Int?,
    @SerialName("articles")
    val news: List<NewsDto>
)

@Serializable
data class NewsDto(
    @SerialName("title")
    val title: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("publishedAt")
    val date: String?,
    @SerialName("urlToImage")
    val imgUrl: String?
)

fun NewsDto.toDomainModel() = News(
    title = this.title ?: "",
    description = this.description ?: "",
    date = this.date ?: "",
    imgUrl = this.imgUrl ?: ""
)