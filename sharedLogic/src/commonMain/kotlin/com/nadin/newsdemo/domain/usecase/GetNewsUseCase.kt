package com.nadin.newsdemo.domain.usecase

import com.nadin.newsdemo.domain.repo.NewsRepo

class GetNewsUseCase(private val repo: NewsRepo) {
    suspend operator fun invoke() = repo.getNews()
}