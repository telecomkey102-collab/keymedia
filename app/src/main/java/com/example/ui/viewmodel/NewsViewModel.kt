package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.model.NewsArticle
import com.example.data.repository.NewsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class NewsViewModel(
    application: Application,
    private val repository: NewsRepository
) : AndroidViewModel(application) {

    // Navigation and UI states
    private val _currentTab = MutableStateFlow(0)
    val currentTab = _currentTab.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedArticle = MutableStateFlow<NewsArticle?>(null)
    val selectedArticle = _selectedArticle.asStateFlow()

    // Articles states
    val allArticles: StateFlow<List<NewsArticle>> = combine(
        repository.allArticles,
        _selectedCategory,
        _searchQuery
    ) { articles, category, query ->
        var result = articles
        if (category != "All") {
            result = result.filter { it.category == category }
        }
        if (query.isNotEmpty()) {
            result = result.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.description.contains(query, ignoreCase = true)
            }
        }
        result
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarkedArticles: StateFlow<List<NewsArticle>> = repository.bookmarkedArticles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val trendingArticles: StateFlow<List<NewsArticle>> = repository.trendingArticles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recommendedArticles: StateFlow<List<NewsArticle>> = repository.recommendedArticles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Preferences & Security
    private val _userInterests = MutableStateFlow(setOf("Movies", "Gaming", "Streaming"))
    val userInterests = _userInterests.asStateFlow()

    private val _is2faEnabled = MutableStateFlow(false)
    val is2faEnabled = _is2faEnabled.asStateFlow()

    private val _otpVerified = MutableStateFlow(false)
    val otpVerified = _otpVerified.asStateFlow()

    private val _isNotificationsEnabled = MutableStateFlow(true)
    val isNotificationsEnabled = _isNotificationsEnabled.asStateFlow()

    // Accessibility settings
    private val _fontScale = MutableStateFlow(1.0f) // 1.0 = Default, 1.2 = Large, 1.4 = Extra Large
    val fontScale = _fontScale.asStateFlow()

    private val _highContrastEnabled = MutableStateFlow(false)
    val highContrastEnabled = _highContrastEnabled.asStateFlow()

    private val _themeMode = MutableStateFlow("System") // "System", "Light", "Dark"
    val themeMode = _themeMode.asStateFlow()

    // AI Briefing
    private val _aiBriefing = MutableStateFlow("")
    val aiBriefing = _aiBriefing.asStateFlow()

    private val _isGeneratingBriefing = MutableStateFlow(false)
    val isGeneratingBriefing = _isGeneratingBriefing.asStateFlow()

    // Breaking updates alerts simulator
    private val _notificationsList = MutableStateFlow<List<String>>(emptyList())
    val notificationsList = _notificationsList.asStateFlow()

    // Analytics Dashboard variables
    val analyticsReadCounts = allArticles.map { articles ->
        articles.associate { it.category to (it.readCount + 1) * 3 } // scale for visual impact
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    init {
        viewModelScope.launch {
            repository.seedDatabaseIfEmpty()
            
            // Sync preferences from DB
            val savedInterests = repository.getPreferenceValue("selected_interests")
            if (savedInterests != null) {
                _userInterests.value = savedInterests.split(",").toSet()
            }

            val saved2fa = repository.getPreferenceValue("is_2fa_enabled")
            if (saved2fa != null) {
                _is2faEnabled.value = saved2fa.toBoolean()
            }

            val savedHighContrast = repository.getPreferenceValue("high_contrast")
            if (savedHighContrast != null) {
                _highContrastEnabled.value = savedHighContrast.toBoolean()
            }

            val savedThemeMode = repository.getPreferenceValue("theme_mode")
            if (savedThemeMode != null) {
                _themeMode.value = savedThemeMode
            }

            val savedFontScale = repository.getPreferenceValue("font_scale")
            if (savedFontScale != null) {
                _fontScale.value = savedFontScale.toFloatOrNull() ?: 1.0f
            }

            val savedBriefing = repository.getPreferenceValue("ai_briefing")
            if (savedBriefing != null) {
                _aiBriefing.value = savedBriefing
            }

            // Perform initial local recommendation update
            repository.updateLocalRecommendations()
        }
    }

    fun selectTab(index: Int) {
        _currentTab.value = index
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectArticle(article: NewsArticle?) {
        _selectedArticle.value = article
        if (article != null) {
            viewModelScope.launch {
                repository.trackArticleRead(article.id)
            }
        }
    }

    fun toggleBookmark(article: NewsArticle) {
        viewModelScope.launch {
            repository.toggleBookmark(article.id, !article.isBookmarked)
        }
    }

    fun toggleInterest(category: String) {
        val current = _userInterests.value.toMutableSet()
        if (current.contains(category)) {
            current.remove(category)
        } else {
            current.add(category)
        }
        _userInterests.value = current
        viewModelScope.launch {
            repository.savePreference("selected_interests", current.joinToString(","))
            repository.updateLocalRecommendations()
        }
    }

    fun toggle2fa(enabled: Boolean) {
        _is2faEnabled.value = enabled
        if (!enabled) {
            _otpVerified.value = false
        }
        viewModelScope.launch {
            repository.savePreference("is_2fa_enabled", enabled.toString())
        }
    }

    fun verifyOtp(code: String): Boolean {
        return if (code == "2026") {
            _otpVerified.value = true
            true
        } else {
            false
        }
    }

    fun toggleNotifications(enabled: Boolean) {
        _isNotificationsEnabled.value = enabled
    }

    fun triggerSimulatedBreakingNews() {
        if (!_isNotificationsEnabled.value) return
        val breakingAlerts = listOf(
            "BREAKING: Quantum computers reach logical gate fidelity milestone of 99.9%!",
            "BREAKING: Exoplanet LHS-1140b confirmed Nitrogen-rich, habitable candidate!",
            "BREAKING: Clean energy bonds hit record $1.2 Trillion capital flow globally!",
            "BREAKING: Underdog team pulls off stunning tactical upset to secure Continental Cup!"
        )
        val alert = breakingAlerts.random()
        _notificationsList.value = listOf(alert) + _notificationsList.value
    }

    fun clearNotifications() {
        _notificationsList.value = emptyList()
    }

    fun setFontScale(scale: Float) {
        _fontScale.value = scale
        viewModelScope.launch {
            repository.savePreference("font_scale", scale.toString())
        }
    }

    fun toggleHighContrast() {
        val next = !_highContrastEnabled.value
        _highContrastEnabled.value = next
        viewModelScope.launch {
            repository.savePreference("high_contrast", next.toString())
        }
    }

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
        viewModelScope.launch {
            repository.savePreference("theme_mode", mode)
        }
    }

    fun generateAiBriefing(apiKey: String) {
        viewModelScope.launch {
            _isGeneratingBriefing.value = true
            val briefingText = repository.generateAiMorningBriefing(apiKey)
            _aiBriefing.value = briefingText
            _isGeneratingBriefing.value = false
        }
    }
}

class NewsViewModelFactory(
    private val application: Application,
    private val repository: NewsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NewsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NewsViewModel(application, repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
