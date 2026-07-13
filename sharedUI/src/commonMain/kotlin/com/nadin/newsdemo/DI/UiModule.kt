package com.nadin.newsdemo.DI

import com.nadin.newsdemo.presentation.FavoriteNews.ViewModel.FavNewsViewModel
import com.nadin.newsdemo.presentation.News.ViewModel.NewsViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Presentation-layer Koin module — lives in sharedUI so it can safely
 * import ViewModels without creating a circular dependency with sharedLogic.
 *
 * Pass this to initKoin() from the platform entry point:
 *   initKoin(extraModules = listOf(uiModule()))
 */
fun uiModule(): Module = module {
    viewModel {
        NewsViewModel(
            getNewsUseCase = get(),
            addNewsToFavoriteUseCase = get(),
            removeNewsFromFavoriteUseCase = get(),
            getFavoriteNewsUseCase = get()
        )
    }

    viewModel {
        FavNewsViewModel(
            removeNewsFromFavoriteUseCase = get(),
            getFavoriteNewsUseCase = get()
        )
    }
}