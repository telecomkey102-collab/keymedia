package com.example.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "articles",
    indices = [
        Index(value = ["category"]),
        Index(value = ["isBookmarked"]),
        Index(value = ["isTrending"]),
        Index(value = ["isRecommended"])
    ]
)
data class NewsArticle(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val url: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String,
    val category: String,
    val isTrending: Boolean = false,
    val isBookmarked: Boolean = false,
    val isRecommended: Boolean = false,
    val readCount: Int = 0,
    val lastReadTimestamp: Long = 0L
)
