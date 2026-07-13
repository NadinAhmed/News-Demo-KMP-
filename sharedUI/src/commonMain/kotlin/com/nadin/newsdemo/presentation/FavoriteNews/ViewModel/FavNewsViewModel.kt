package com.nadin.newsdemo.presentation.FavoriteNews.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nadin.newsdemo.domain.usecase.GetFavouriteNewsUseCase
import com.nadin.newsdemo.domain.usecase.RemoveNewsFromFavoriteUseCase
import com.nadin.newsdemo.presentation.Helpers.UiNews
import com.nadin.newsdemo.presentation.Helpers.toDomainModel
import com.nadin.newsdemo.presentation.Helpers.toUiModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavNewsViewModel(
    private val removeNewsFromFavoriteUseCase: RemoveNewsFromFavoriteUseCase,
    getFavoriteNewsUseCase: GetFavouriteNewsUseCase
) : ViewModel() {

    val favoriteNews =
        getFavoriteNewsUseCase().map { it.map { news -> news.toUiModel(isFavorite = true) } }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )


    fun removeFromFavorites(news: UiNews) {
        viewModelScope.launch {
            removeNewsFromFavoriteUseCase(news.toDomainModel())
        }
    }
}