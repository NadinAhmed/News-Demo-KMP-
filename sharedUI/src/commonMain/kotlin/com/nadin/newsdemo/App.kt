package com.nadin.newsdemo

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nadin.newsdemo.presentation.FavoriteNews.View.FavNewsScreen
import com.nadin.newsdemo.presentation.News.View.NewsScreen
import kotlinx.serialization.Serializable

// ---------------------------------------------------------------------------
// Route definitions (type-safe navigation)
// ---------------------------------------------------------------------------

@Serializable
object NewsRoute

@Serializable
object FavoritesRoute

// ---------------------------------------------------------------------------
// Bottom nav items descriptor
// ---------------------------------------------------------------------------

private data class BottomNavItem(
    val label: String,
    val selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
)

private val bottomNavItems = listOf(
    BottomNavItem(
        label = "News",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    BottomNavItem(
        label = "Saved",
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Default.BookmarkBorder
    )
)

// ---------------------------------------------------------------------------
// App root
// ---------------------------------------------------------------------------

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = backStackEntry?.destination

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = androidx.compose.ui.unit.Dp.Unspecified
                ) {
                    val isOnNews = currentDestination?.hasRoute<NewsRoute>() == true
                    val isOnFavorites = currentDestination?.hasRoute<FavoritesRoute>() == true

                    bottomNavItems.forEachIndexed { index, item ->
                        val selected = if (index == 0) isOnNews || (!isOnFavorites) else isOnFavorites
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                when (index) {
                                    0 -> navController.navigate(NewsRoute) {
                                        popUpTo(NewsRoute) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                    1 -> navController.navigate(FavoritesRoute) {
                                        popUpTo(NewsRoute)
                                        launchSingleTop = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                                    )
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = NewsRoute,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<NewsRoute> {
                    NewsScreen(modifier = Modifier.fillMaxSize())
                }
                composable<FavoritesRoute> {
                    FavNewsScreen(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}