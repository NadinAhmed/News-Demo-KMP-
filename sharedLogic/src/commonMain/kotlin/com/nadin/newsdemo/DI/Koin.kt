package com.nadin.newsdemo.DI

import com.nadin.newsdemo.data.datasource.local.dao.NewsDao
import com.nadin.newsdemo.data.datasource.local.db.getDatabaseBuilder
import com.nadin.newsdemo.data.repo.NewsRepoImpl
import com.nadin.newsdemo.data.service.NewsService
import com.nadin.newsdemo.domain.repo.NewsRepo
import com.nadin.newsdemo.domain.usecase.AddNewsToFavoriteUseCase
import com.nadin.newsdemo.domain.usecase.GetFavouriteNewsUseCase
import com.nadin.newsdemo.domain.usecase.GetNewsUseCase
import com.nadin.newsdemo.domain.usecase.RemoveNewsFromFavoriteUseCase
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

fun initKoin(
    extraModules: List<Module> = emptyList(),
    appDeclaration: KoinAppDeclaration = {}
) = startKoin {
    appDeclaration()
    modules(listOf(appModule()) + extraModules)
}

fun appModule(): Module = module {
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
            install(Logging) {
                level = LogLevel.ALL
            }
        }
    }

    single {
        NewsService(get())
    }

    single<NewsDao> {
        getDatabaseBuilder()
            .setDriver(androidx.sqlite.driver.bundled.BundledSQLiteDriver())
            .build()
            .dao
    }

    single<NewsRepo> {
        NewsRepoImpl(get(), get())
    }

    factory { GetNewsUseCase(get()) }

    factory { AddNewsToFavoriteUseCase(get()) }

    factory { RemoveNewsFromFavoriteUseCase(get()) }

    factory { GetFavouriteNewsUseCase(get()) }
}