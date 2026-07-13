package com.nadin.newsdemo.domain.usecase

import com.nadin.newsdemo.domain.model.News
import com.nadin.newsdemo.domain.repo.NewsRepo

class AddNewsToFavoriteUseCase(private val repo: NewsRepo) {
    suspend operator fun invoke(news: News) = repo.addNewsToFavorites(news)
}