package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.NewsArticle
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("SELECT * FROM articles ORDER BY publishedAt DESC")
    fun getAllArticles(): Flow<List<NewsArticle>>

    @Query("SELECT * FROM articles WHERE category = :category ORDER BY publishedAt DESC")
    fun getArticlesByCategory(category: String): Flow<List<NewsArticle>>

    @Query("SELECT * FROM articles WHERE isBookmarked = 1 ORDER BY publishedAt DESC")
    fun getBookmarkedArticles(): Flow<List<NewsArticle>>

    @Query("SELECT * FROM articles WHERE isTrending = 1 ORDER BY publishedAt DESC")
    fun getTrendingArticles(): Flow<List<NewsArticle>>

    @Query("SELECT * FROM articles WHERE isRecommended = 1 ORDER BY publishedAt DESC")
    fun getRecommendedArticles(): Flow<List<NewsArticle>>

    @Query("SELECT * FROM articles WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun searchArticles(query: String): Flow<List<NewsArticle>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<NewsArticle>)

    @Query("UPDATE articles SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)

    @Query("UPDATE articles SET isRecommended = :isRecommended WHERE id = :id")
    suspend fun updateRecommendationStatus(id: String, isRecommended: Boolean)

    @Query("UPDATE articles SET readCount = readCount + 1, lastReadTimestamp = :timestamp WHERE id = :id")
    suspend fun incrementReadCount(id: String, timestamp: Long)

    @Query("SELECT * FROM articles ORDER BY readCount DESC LIMIT :limit")
    suspend fun getTopReadArticles(limit: Int): List<NewsArticle>

    @Query("DELETE FROM articles WHERE isBookmarked = 0")
    suspend fun clearNonBookmarkedArticles()

    @Query("DELETE FROM articles")
    suspend fun deleteAllArticles()
}
