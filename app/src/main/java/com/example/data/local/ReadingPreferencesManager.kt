package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.noorDataStore: DataStore<Preferences> by preferencesDataStore(name = "noor_preferences")

data class ReaderPreferences(
    val appThemeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val readingSurface: ReadingSurfaceMode = ReadingSurfaceMode.PAPER,
    val fontOption: ReadingFontOption = ReadingFontOption.AMIRI,
    val fontSizeSp: Float = 20f,
    val lineSpacingMultiplier: Float = 1.65f,
    val distractionFree: Boolean = false,
    val lastReadRoute: String = "surah_reader/1",
    val lastReadTitle: String = "سورة الفاتحة",
    val lastReadSubtitle: String = "القرآن الكريم — البداية",
    val selectedQiraatImamId: String = "asim",
    val selectedQiraatRawiId: String = "hafs"
)

class ReadingPreferencesManager(private val context: Context) {

    private object Keys {
        val APP_THEME = stringPreferencesKey("app_theme")
        val READING_SURFACE = stringPreferencesKey("reading_surface")
        val FONT_OPTION = stringPreferencesKey("font_option")
        val FONT_SIZE_SP = floatPreferencesKey("font_size_sp")
        val LINE_SPACING = floatPreferencesKey("line_spacing")
        val DISTRACTION_FREE = booleanPreferencesKey("distraction_free")
        val LAST_READ_ROUTE = stringPreferencesKey("last_read_route")
        val LAST_READ_TITLE = stringPreferencesKey("last_read_title")
        val LAST_READ_SUBTITLE = stringPreferencesKey("last_read_subtitle")
        val QIRAAT_IMAM_ID = stringPreferencesKey("qiraat_imam_id")
        val QIRAAT_RAWI_ID = stringPreferencesKey("qiraat_rawi_id")
    }

    val preferencesFlow: Flow<ReaderPreferences> = context.noorDataStore.data.map { prefs ->
        ReaderPreferences(
            appThemeMode = AppThemeMode.fromKey(prefs[Keys.APP_THEME] ?: AppThemeMode.SYSTEM.key),
            readingSurface = ReadingSurfaceMode.fromKey(prefs[Keys.READING_SURFACE] ?: ReadingSurfaceMode.PAPER.key),
            fontOption = ReadingFontOption.fromKey(prefs[Keys.FONT_OPTION] ?: ReadingFontOption.AMIRI.key),
            fontSizeSp = prefs[Keys.FONT_SIZE_SP] ?: 20f,
            lineSpacingMultiplier = prefs[Keys.LINE_SPACING] ?: 1.65f,
            distractionFree = prefs[Keys.DISTRACTION_FREE] ?: false,
            lastReadRoute = prefs[Keys.LAST_READ_ROUTE] ?: "surah_reader/1",
            lastReadTitle = prefs[Keys.LAST_READ_TITLE] ?: "سورة الفاتحة",
            lastReadSubtitle = prefs[Keys.LAST_READ_SUBTITLE] ?: "القرآن الكريم — الجزء الأول",
            selectedQiraatImamId = prefs[Keys.QIRAAT_IMAM_ID] ?: "asim",
            selectedQiraatRawiId = prefs[Keys.QIRAAT_RAWI_ID] ?: "hafs"
        )
    }

    suspend fun setAppThemeMode(mode: AppThemeMode) {
        context.noorDataStore.edit { it[Keys.APP_THEME] = mode.key }
    }

    suspend fun setReadingSurface(surface: ReadingSurfaceMode) {
        context.noorDataStore.edit { it[Keys.READING_SURFACE] = surface.key }
    }

    suspend fun setFontOption(option: ReadingFontOption) {
        context.noorDataStore.edit { it[Keys.FONT_OPTION] = option.key }
    }

    suspend fun setFontSize(sizeSp: Float) {
        context.noorDataStore.edit { it[Keys.FONT_SIZE_SP] = sizeSp.coerceIn(14f, 34f) }
    }

    suspend fun setLineSpacing(multiplier: Float) {
        context.noorDataStore.edit { it[Keys.LINE_SPACING] = multiplier.coerceIn(1.3f, 2.2f) }
    }

    suspend fun setDistractionFree(enabled: Boolean) {
        context.noorDataStore.edit { it[Keys.DISTRACTION_FREE] = enabled }
    }

    suspend fun updateLastRead(route: String, title: String, subtitle: String) {
        context.noorDataStore.edit {
            it[Keys.LAST_READ_ROUTE] = route
            it[Keys.LAST_READ_TITLE] = title
            it[Keys.LAST_READ_SUBTITLE] = subtitle
        }
    }

    suspend fun setSelectedQiraat(imamId: String, rawiId: String) {
        context.noorDataStore.edit {
            it[Keys.QIRAAT_IMAM_ID] = imamId
            it[Keys.QIRAAT_RAWI_ID] = rawiId
        }
    }

    suspend fun resetAll() {
        context.noorDataStore.edit { it.clear() }
    }
}
