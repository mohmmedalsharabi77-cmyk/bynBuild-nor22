package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.LibraryJourneysAndCalendarData
import com.example.data.local.BookProgressEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.ErrorReportEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.JourneyProgressEntity
import com.example.data.local.NoorDatabase
import com.example.data.local.NoteEntity
import com.example.data.local.OfflinePackEntity
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReadingHistoryEntity
import com.example.data.local.ReadingPreferencesManager
import com.example.data.model.ContentType
import com.example.data.model.DailySpotlight
import com.example.data.model.SearchResultItem
import com.example.data.repository.NoorRepository
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoorRepository

    init {
        val db = NoorDatabase.getInstance(application)
        val prefs = ReadingPreferencesManager(application)
        repository = NoorRepository(db.noorDao(), prefs)
        viewModelScope.launch {
            repository.ensureDefaultOfflinePacksInitialized()
        }
    }

    val preferences: StateFlow<ReaderPreferences> = repository.preferences
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ReaderPreferences())

    val favorites: StateFlow<List<FavoriteEntity>> = repository.favorites
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notes: StateFlow<List<NoteEntity>> = repository.notes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val readingHistory: StateFlow<List<ReadingHistoryEntity>> = repository.readingHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookProgressList: StateFlow<List<BookProgressEntity>> = repository.allBookProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedJourneySteps: StateFlow<List<JourneyProgressEntity>> = repository.completedJourneySteps
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val offlinePacks: StateFlow<List<OfflinePackEntity>> = repository.offlinePacks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LibraryJourneysAndCalendarData.defaultOfflinePacks)

    val errorReports: StateFlow<List<ErrorReportEntity>> = repository.errorReports
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _dailySpotlight = MutableStateFlow(repository.buildDailySpotlight())
    val dailySpotlight: StateFlow<DailySpotlight> = _dailySpotlight.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<SearchResultItem>>(emptyList())
    val searchResults: StateFlow<List<SearchResultItem>> = _searchResults.asStateFlow()

    private val _dhikrCounts = MutableStateFlow<Map<String, Int>>(emptyMap())
    val dhikrCounts: StateFlow<Map<String, Int>> = _dhikrCounts.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        _searchResults.value = repository.searchAllContent(query)
    }

    fun incrementDhikrCount(dhikrId: String, maxTarget: Int) {
        val current = _dhikrCounts.value[dhikrId] ?: 0
        if (current < maxTarget) {
            _dhikrCounts.value = _dhikrCounts.value + (dhikrId to (current + 1))
        }
    }

    fun resetDhikrCount(dhikrId: String) {
        _dhikrCounts.value = _dhikrCounts.value + (dhikrId to 0)
    }

    fun toggleFavorite(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        subtitle: String,
        source: String,
        route: String
    ) {
        val exists = favorites.value.any { it.key == key }
        viewModelScope.launch {
            repository.toggleFavorite(key, contentType, itemId, title, subtitle, source, route, exists)
        }
    }

    fun toggleBookmark(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        locationLabel: String,
        route: String
    ) {
        val exists = bookmarks.value.any { it.key == key }
        viewModelScope.launch {
            repository.toggleBookmark(key, contentType, itemId, title, locationLabel, route, exists)
        }
    }

    fun addNote(contentType: ContentType, itemId: String, itemTitle: String, text: String) {
        viewModelScope.launch {
            repository.addNote(contentType, itemId, itemTitle, text)
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch { repository.deleteNote(id) }
    }

    fun recordVisit(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        progressLabel: String,
        route: String
    ) {
        viewModelScope.launch {
            repository.recordReadingVisit(key, contentType, itemId, title, progressLabel, route)
        }
    }

    fun saveBookProgress(bookId: String, chapterIndex: Int, pageIndex: Int, flatPage: Int, totalPages: Int) {
        viewModelScope.launch {
            repository.saveBookProgress(bookId, chapterIndex, pageIndex, flatPage, totalPages)
        }
    }

    fun toggleJourneyStep(journeyId: String, stepId: String) {
        val isCompleted = completedJourneySteps.value.any { it.stepId == stepId && it.isCompleted }
        viewModelScope.launch {
            repository.toggleJourneyStep(journeyId, stepId, !isCompleted)
        }
    }

    fun toggleOfflinePack(pack: OfflinePackEntity) {
        viewModelScope.launch { repository.toggleOfflinePack(pack) }
    }

    fun submitErrorReport(reference: String, category: String, details: String) {
        viewModelScope.launch { repository.submitErrorReport(reference, category, details) }
    }

    fun clearAllLocalData() {
        viewModelScope.launch { repository.clearAllLocalUserData() }
    }

    fun setAppThemeMode(mode: AppThemeMode) {
        viewModelScope.launch { repository.setAppThemeMode(mode) }
    }

    fun setReadingSurface(surface: ReadingSurfaceMode) {
        viewModelScope.launch { repository.setReadingSurface(surface) }
    }

    fun setFontOption(option: ReadingFontOption) {
        viewModelScope.launch { repository.setFontOption(option) }
    }

    fun setFontSize(sizeSp: Float) {
        viewModelScope.launch { repository.setFontSize(sizeSp) }
    }

    fun setLineSpacing(multiplier: Float) {
        viewModelScope.launch { repository.setLineSpacing(multiplier) }
    }

    fun setDistractionFree(enabled: Boolean) {
        viewModelScope.launch { repository.setDistractionFree(enabled) }
    }

    fun setSelectedQiraat(imamId: String, rawiId: String) {
        viewModelScope.launch { repository.setSelectedQiraat(imamId, rawiId) }
    }
}
