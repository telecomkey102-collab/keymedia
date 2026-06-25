package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Poll
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.outlined.Poll
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.example.data.db.AppDatabase
import com.example.data.repository.NewsRepository
import com.example.ui.screens.ArticleDetailScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.FeedScreen
import com.example.ui.screens.OfflineLibraryScreen
import com.example.ui.screens.PreferencesScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.NewsViewModel
import com.example.ui.viewmodel.NewsViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Room database and repository setup
        val database = AppDatabase.getDatabase(this)
        val repository = NewsRepository(database.articleDao(), database.preferenceDao())
        
        // NewsViewModel initialization via factory
        val viewModelFactory = NewsViewModelFactory(application, repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[NewsViewModel::class.java]

        setContent {
            var showSplash by remember { mutableStateOf(true) }
            val highContrastEnabled by viewModel.highContrastEnabled.collectAsState()
            val themeMode by viewModel.themeMode.collectAsState()
            val currentTab by viewModel.currentTab.collectAsState()
            val selectedArticle by viewModel.selectedArticle.collectAsState()
            val fontScale by viewModel.fontScale.collectAsState()

            val isDarkTheme = when (themeMode) {
                "Light" -> false
                "Dark" -> true
                else -> isSystemInDarkTheme()
            }

            MyApplicationTheme(
                darkTheme = isDarkTheme,
                highContrast = highContrastEnabled
            ) {
                if (showSplash) {
                    SplashScreen(
                        onDismiss = { showSplash = false },
                        modifier = Modifier.fillMaxSize()
                    )
                } else if (selectedArticle != null) {
                    // Open full screen detail if article selected
                    ArticleDetailScreen(
                        article = selectedArticle!!,
                        viewModel = viewModel,
                        onBack = { viewModel.selectArticle(null) },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // Main scaffold containing bottom navigation tabs
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        bottomBar = {
                            Surface(
                                modifier = Modifier
                                    .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                                    .windowInsetsPadding(WindowInsets.navigationBars)
                                    .testTag("bottom_nav_bar"),
                                shape = RoundedCornerShape(24.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                                tonalElevation = 8.dp,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
                            ) {
                                NavigationBar(
                                    containerColor = Color.Transparent,
                                    tonalElevation = 0.dp,
                                    windowInsets = WindowInsets(0, 0, 0, 0)
                                ) {
                                    NavigationBarItem(
                                        selected = currentTab == 0,
                                        onClick = { viewModel.selectTab(0) },
                                        icon = {
                                            Icon(
                                                imageVector = if (currentTab == 0) Icons.Filled.Newspaper else Icons.Outlined.Newspaper,
                                                contentDescription = "Feed Tab"
                                            )
                                        },
                                        label = { Text("Feed", fontSize = 11.sp * fontScale) },
                                        modifier = Modifier.testTag("tab_feed")
                                    )
                                    NavigationBarItem(
                                        selected = currentTab == 1,
                                        onClick = { viewModel.selectTab(1) },
                                        icon = {
                                            Icon(
                                                imageVector = if (currentTab == 1) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                                contentDescription = "Offline Saved Tab"
                                            )
                                        },
                                        label = { Text("Library", fontSize = 11.sp * fontScale) },
                                        modifier = Modifier.testTag("tab_library")
                                    )
                                    NavigationBarItem(
                                        selected = currentTab == 2,
                                        onClick = { viewModel.selectTab(2) },
                                        icon = {
                                            Icon(
                                                imageVector = if (currentTab == 2) Icons.Filled.Settings else Icons.Outlined.Settings,
                                                contentDescription = "Preferences Tab"
                                            )
                                        },
                                        label = { Text("Settings", fontSize = 11.sp * fontScale) },
                                        modifier = Modifier.testTag("tab_preferences")
                                    )
                                    NavigationBarItem(
                                        selected = currentTab == 3,
                                        onClick = { viewModel.selectTab(3) },
                                        icon = {
                                            Icon(
                                                imageVector = if (currentTab == 3) Icons.Filled.Poll else Icons.Outlined.Poll,
                                                contentDescription = "Analytics Telemetry Tab"
                                            )
                                        },
                                        label = { Text("Analytics", fontSize = 11.sp * fontScale) },
                                        modifier = Modifier.testTag("tab_analytics")
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        AnimatedContent(
                            targetState = currentTab,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "screen_transition",
                            modifier = Modifier.padding(innerPadding)
                        ) { tabIndex ->
                            when (tabIndex) {
                                0 -> FeedScreen(viewModel = viewModel)
                                1 -> OfflineLibraryScreen(viewModel = viewModel)
                                2 -> PreferencesScreen(viewModel = viewModel)
                                3 -> AnalyticsScreen(viewModel = viewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}
