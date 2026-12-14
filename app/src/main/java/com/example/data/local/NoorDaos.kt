package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoorDao {
    // Favorites
    @Query("SELECT * FROM favorites ORDER BY createdAt DESC")
    fun observeFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(item: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE `key` = :key")
    suspend fun deleteFavorite(key: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE `key` = :key)")
    fun observeIsFavorite(key: String): Flow<Boolean>

    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(item: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE `key` = :key")
    suspend fun deleteBookmark(key: String)

    // Notes
    @Query("SELECT * FROM user_notes ORDER BY updatedAt DESC")
    fun observeNotes(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM user_notes WHERE itemId = :itemId ORDER BY updatedAt DESC")
    fun observeNotesForItem(itemId: String): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Query("DELETE FROM user_notes WHERE id = :id")
    suspend fun deleteNote(id: Long)

    // Reading History
    @Query("SELECT * FROM reading_history ORDER BY visitedAt DESC LIMIT 30")
    fun observeReadingHistory(): Flow<List<ReadingHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReadingHistory(entry: ReadingHistoryEntity)

    // Book Progress
    @Query("SELECT * FROM book_progress ORDER BY updatedAt DESC")
    fun observeAllBookProgress(): Flow<List<BookProgressEntity>>

    @Query("SELECT * FROM book_progress WHERE bookId = :bookId")
    fun observeBookProgress(bookId: String): Flow<BookProgressEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookProgress(progress: BookProgressEntity)

    // Knowledge Journeys
    @Query("SELECT * FROM journey_progress WHERE isCompleted = 1")
    fun observeCompletedJourneySteps(): Flow<List<JourneyProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertJourneyProgress(progress: JourneyProgressEntity)

    // Offline Packs
    @Query("SELECT * FROM offline_packs ORDER BY isBundledCore DESC, title ASC")
    fun observeOfflinePacks(): Flow<List<OfflinePackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertOfflinePacks(packs: List<OfflinePackEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertOfflinePack(pack: OfflinePackEntity)

    // Error Reports
    @Query("SELECT * FROM error_reports ORDER BY createdAt DESC")
    fun observeErrorReports(): Flow<List<ErrorReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertErrorReport(report: ErrorReportEntity)

    // Clear all local user data (preserving core pack catalog)
    @Query("DELETE FROM favorites")
    suspend fun clearFavorites()

    @Query("DELETE FROM bookmarks")
    suspend fun clearBookmarks()

    @Query("DELETE FROM user_notes")
    suspend fun clearNotes()

    @Query("DELETE FROM reading_history")
    suspend fun clearHistory()

    @Query("DELETE FROM book_progress")
    suspend fun clearBookProgress()

    @Query("DELETE FROM journey_progress")
    suspend fun clearJourneyProgress()

    @Query("DELETE FROM error_reports")
    suspend fun clearErrorReports()
}
