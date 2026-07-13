package com.nadin.newsdemo.presentation.News.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nadin.newsdemo.domain.usecase.AddNewsToFavoriteUseCase
import com.nadin.newsdemo.domain.usecase.GetFavouriteNewsUseCase
import com.nadin.newsdemo.domain.usecase.GetNewsUseCase
import com.nadin.newsdemo.domain.usecase.RemoveNewsFromFavoriteUseCase
import com.nadin.newsdemo.presentation.Helpers.UiNews
import com.nadin.newsdemo.presentation.Helpers.UiState
import com.nadin.newsdemo.presentation.Helpers.toDomainModel
import com.nadin.newsdemo.presentation.Helpers.toUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewsViewModel(
    private val getNewsUseCase: GetNewsUseCase,
    private val addNewsToFavoriteUseCase: AddNewsToFavoriteUseCase,
    private val removeNewsFromFavoriteUseCase: RemoveNewsFromFavoriteUseCase,
    getFavoriteNewsUseCase: GetFavouriteNewsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state = _state.combine(getFavoriteNewsUseCase()) { currentState, favorites ->
        val updateNews = currentState.news.map { news ->
            val favoriteMatch = favorites.find { it.title == news.title }
            news.copy(
                isFavorite = favoriteMatch != null,
                id = favoriteMatch?.id ?: news.id
            )
        }
        currentState.copy(news = updateNews)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        UiState()
    )

    init {
        getArticles()
    }

    fun getArticles() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, errorMessage = null)
            }
            try {
                val news = getNewsUseCase()
                _state.update {
                    it.copy(
                        isLoading = false,
                        news = news.map { news -> news.toUiModel() })
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, errorMessage = e.message ?: "An error occurred")
                }
            }
        }
    }

    fun toggleFavorite(news: UiNews) {
        viewModelScope.launch {
            if (news.isFavorite) {
                removeNewsFromFavoriteUseCase(news.toDomainModel())
            } else {
                addNewsToFavoriteUseCase(news.toDomainModel())
            }
        }
    }

    fun resetError() {
        _state.update {
            it.copy(errorMessage = null)
        }
    }
}

