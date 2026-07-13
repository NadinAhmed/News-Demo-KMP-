package com.nadin.newsdemo.presentation.FavoriteNews.composables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nadin.newsdemo.presentation.Helpers.UiNews

@Composable
fun FavList(
    favorites: List<UiNews>,
    onRemove: (UiNews) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        itemsIndexed(favorites, key = { _, item -> item.title }) { index, item ->
            var visible by remember { mutableStateOf(true) }

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(300, delayMillis = index * 40)) +
                        slideInVertically(tween(300, delayMillis = index * 40)) { it / 4 },
                exit = slideOutHorizontally(tween(300)) { it } + fadeOut(tween(200))
            ) {
                FavNewsCard(
                    news = item,
                    onRemove = {
                        visible = false
                        onRemove(item)
                    }
                )
            }
        }
    }
}