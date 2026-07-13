package com.nadin.newsdemo.domain.usecase

import com.nadin.newsdemo.domain.repo.NewsRepo

class GetFavouriteNewsUseCase(private val repo: NewsRepo) {
    operator fun invoke() = repo.getFavoriteNews()
}