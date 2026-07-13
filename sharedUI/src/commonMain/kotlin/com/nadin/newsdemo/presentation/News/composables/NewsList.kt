package com.nadin.newsdemo.presentation.News.composables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nadin.newsdemo.presentation.Helpers.UiNews

@Composable
fun NewsList(
    news: List<UiNews>,
    onToggleFavorite: (UiNews) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        itemsIndexed(news, key = { _, item -> item.title }) { index, item ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(tween(300, delayMillis = index * 40)) +
                        slideInVertically(tween(300, delayMillis = index * 40)) { it / 4 }
            ) {
                NewsCard(
                    news = item,
                    onToggleFavorite = { onToggleFavorite(item) }
                )
            }
        }
    }
}