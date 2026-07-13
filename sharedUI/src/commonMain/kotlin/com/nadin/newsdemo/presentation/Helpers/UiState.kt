package com.nadin.newsdemo.presentation.Helpers

data class UiState(
    val isLoading: Boolean = false,
    val news: List<UiNews> = emptyList(),
    val errorMessage: String? = null
)