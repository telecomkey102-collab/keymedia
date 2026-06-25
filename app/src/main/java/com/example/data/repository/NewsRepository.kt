package com.example.data.repository

import com.example.data.api.GeminiClient
import com.example.data.api.GeminiContent
import com.example.data.api.GeminiPart
import com.example.data.api.GeminiRequest
import com.example.data.db.ArticleDao
import com.example.data.db.PreferenceDao
import com.example.data.model.NewsArticle
import com.example.data.model.SeedData
import com.example.data.model.UserPreference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class NewsRepository(
    private val articleDao: ArticleDao,
    private val preferenceDao: PreferenceDao
) {
    val allArticles: Flow<List<NewsArticle>> = articleDao.getAllArticles()
    val bookmarkedArticles: Flow<List<NewsArticle>> = articleDao.getBookmarkedArticles()
    val trendingArticles: Flow<List<NewsArticle>> = articleDao.getTrendingArticles()
    val recommendedArticles: Flow<List<NewsArticle>> = articleDao.getRecommendedArticles()

    fun getArticlesByCategory(category: String): Flow<List<NewsArticle>> =
        articleDao.getArticlesByCategory(category)

    fun searchArticles(query: String): Flow<List<NewsArticle>> =
        articleDao.searchArticles(query)

    fun getPreference(key: String): Flow<UserPreference?> =
        preferenceDao.getPreferenceFlow(key)

    suspend fun getPreferenceValue(key: String): String? =
        preferenceDao.getPreferenceValue(key)

    suspend fun savePreference(key: String, value: String) {
        preferenceDao.savePreference(UserPreference(key, value))
    }

    suspend fun toggleBookmark(articleId: String, isBookmarked: Boolean) {
        articleDao.updateBookmarkStatus(articleId, isBookmarked)
    }

    suspend fun trackArticleRead(articleId: String) {
        val timestamp = System.currentTimeMillis()
        articleDao.incrementReadCount(articleId, timestamp)
        // Run recommendation update on reading history change!
        updateLocalRecommendations()
    }

    suspend fun seedDatabaseIfEmpty() {
        val existing = articleDao.getAllArticles().first()
        val hasMoviesCategory = existing.any { it.category == "Movies" }
        if (existing.isEmpty() || !hasMoviesCategory) {
            articleDao.deleteAllArticles()
            articleDao.insertArticles(SeedData.defaultArticles)
            // Save initial preferences
            val currentInterests = preferenceDao.getPreferenceValue("selected_interests")
            if (currentInterests == null || 
                currentInterests == "Technology,Science" || 
                currentInterests == "Technology,World,Finance") {
                preferenceDao.savePreference(UserPreference("selected_interests", "Movies,Gaming,Streaming"))
            }
        }
    }

    suspend fun updateLocalRecommendations() {
        val all = articleDao.getAllArticles().first()
        val interests = preferenceDao.getPreferenceValue("selected_interests")?.split(",") ?: emptyList()
        val topRead = articleDao.getTopReadArticles(3)
        val topCategories = topRead.map { it.category }.distinct()

        all.forEach { article ->
            val matchesInterest = interests.contains(article.category)
            val matchesReadingHistory = topCategories.contains(article.category)
            
            // Mark as recommended if it matches interests or reading history
            val isRecommended = matchesInterest || matchesReadingHistory || article.isTrending
            articleDao.updateRecommendationStatus(article.id, isRecommended)
        }
    }

    suspend fun generateAiMorningBriefing(apiKey: String): String = withContext(Dispatchers.IO) {
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "API Key not configured. Please enter your Gemini API key in the Secrets Panel to generate personalized AI Briefings."
        }

        val interests = preferenceDao.getPreferenceValue("selected_interests") ?: "Movies,Gaming,Streaming"
        val topRead = articleDao.getTopReadArticles(3)
        val topReadText = if (topRead.isEmpty()) {
            "No reading history yet."
        } else {
            topRead.joinToString("; ") { "'${it.title}' (category: ${it.category})" }
        }

        val prompt = """
            You are a highly polished personal news assistant. Based on the user's preferred topics: [$interests] and their recent reading history: [$topReadText], generate a personalized, elegant morning news briefing summary.
            Include 3 brief, distinct bullet points of simulated trending breakthroughs matching their profile.
            Adopt a premium, insightful tone. Do not use markdown headers or lists, keep it as clean paragraphs. Keep it under 200 words.
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(
                    parts = listOf(GeminiPart(text = prompt))
                )
            )
        )

        try {
            val response = GeminiClient.service.generateContent(apiKey, request)
            val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (!text.isNullOrEmpty()) {
                savePreference("ai_briefing", text)
                text
            } else {
                "Unable to generate briefing. Please check your network and API key configuration."
            }
        } catch (e: Exception) {
            "Error generating briefing: ${e.message}"
        }
    }
}
