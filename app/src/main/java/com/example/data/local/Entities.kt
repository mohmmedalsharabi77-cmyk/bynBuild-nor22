package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val key: String, // e.g. "AYAH:1:1" or "HADITH:nawawi_1"
    val contentType: String,
    val itemId: String,
    val title: String,
    val subtitle: String,
    val source: String,
    val route: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val key: String,
    val contentType: String,
    val itemId: String,
    val title: String,
    val locationLabel: String,
    val route: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val contentType: String,
    val itemId: String,
    val itemTitle: String,
    val noteText: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_history")
data class ReadingHistoryEntity(
    @PrimaryKey val key: String,
    val contentType: String,
    val itemId: String,
    val title: String,
    val progressLabel: String,
    val route: String,
    val visitedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "book_progress")
data class BookProgressEntity(
    @PrimaryKey val bookId: String,
    val currentChapterIndex: Int,
    val currentPageIndex: Int,
    val flatPageNumber: Int,
    val totalPages: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "journey_progress")
data class JourneyProgressEntity(
    @PrimaryKey val stepId: String,
    val journeyId: String,
    val isCompleted: Boolean,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "offline_packs")
data class OfflinePackEntity(
    @PrimaryKey val packId: String,
    val title: String,
    val description: String,
    val sizeLabel: String,
    val isDownloaded: Boolean,
    val isBundledCore: Boolean,
    val statusNote: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "error_reports")
data class ErrorReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val contentReference: String,
    val issueCategory: String,
    val details: String,
    val createdAt: Long = System.currentTimeMillis()
)
