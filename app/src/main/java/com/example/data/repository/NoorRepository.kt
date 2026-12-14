package com.example.data.repository

import com.example.data.content.CompanionsHistoryAndAdhkarData
import com.example.data.content.HadithAndSunnahData
import com.example.data.content.LibraryJourneysAndCalendarData
import com.example.data.content.QiraatAndTafsirData
import com.example.data.content.QuranSurahsCatalog
import com.example.data.content.QuranVerifiedTexts
import com.example.data.content.SeerahAndProphetsData
import com.example.data.local.BookProgressEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.ErrorReportEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.JourneyProgressEntity
import com.example.data.local.NoorDao
import com.example.data.local.NoteEntity
import com.example.data.local.OfflinePackEntity
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReadingHistoryEntity
import com.example.data.local.ReadingPreferencesManager
import com.example.data.model.ContentType
import com.example.data.model.DailySpotlight
import com.example.data.model.SearchResultItem
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class NoorRepository(
    private val dao: NoorDao,
    private val prefsManager: ReadingPreferencesManager
) {
    val preferences: Flow<ReaderPreferences> = prefsManager.preferencesFlow
    val favorites: Flow<List<FavoriteEntity>> = dao.observeFavorites()
    val bookmarks: Flow<List<BookmarkEntity>> = dao.observeBookmarks()
    val notes: Flow<List<NoteEntity>> = dao.observeNotes()
    val readingHistory: Flow<List<ReadingHistoryEntity>> = dao.observeReadingHistory()
    val allBookProgress: Flow<List<BookProgressEntity>> = dao.observeAllBookProgress()
    val completedJourneySteps: Flow<List<JourneyProgressEntity>> = dao.observeCompletedJourneySteps()
    val offlinePacks: Flow<List<OfflinePackEntity>> = dao.observeOfflinePacks()
    val errorReports: Flow<List<ErrorReportEntity>> = dao.observeErrorReports()

    suspend fun ensureDefaultOfflinePacksInitialized() {
        dao.upsertOfflinePacks(LibraryJourneysAndCalendarData.defaultOfflinePacks)
    }

    suspend fun toggleOfflinePack(pack: OfflinePackEntity) {
        dao.upsertOfflinePack(
            pack.copy(
                isDownloaded = !pack.isDownloaded,
                statusNote = if (!pack.isDownloaded) "تم التحقق والتثبيت محلياً" else "تم تفريغ الحزمة الإضافية",
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleFavorite(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        subtitle: String,
        source: String,
        route: String,
        currentlyFavorite: Boolean
    ) {
        if (currentlyFavorite) {
            dao.deleteFavorite(key)
        } else {
            dao.insertFavorite(
                FavoriteEntity(
                    key = key,
                    contentType = contentType.arabicLabel,
                    itemId = itemId,
                    title = title,
                    subtitle = subtitle,
                    source = source,
                    route = route
                )
            )
        }
    }

    suspend fun toggleBookmark(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        locationLabel: String,
        route: String,
        currentlyBookmarked: Boolean
    ) {
        if (currentlyBookmarked) {
            dao.deleteBookmark(key)
        } else {
            dao.insertBookmark(
                BookmarkEntity(
                    key = key,
                    contentType = contentType.arabicLabel,
                    itemId = itemId,
                    title = title,
                    locationLabel = locationLabel,
                    route = route
                )
            )
        }
    }

    suspend fun addNote(contentType: ContentType, itemId: String, itemTitle: String, text: String) {
        if (text.isBlank()) return
        dao.insertNote(
            NoteEntity(
                contentType = contentType.arabicLabel,
                itemId = itemId,
                itemTitle = itemTitle,
                noteText = text.trim()
            )
        )
    }

    suspend fun deleteNote(id: Long) = dao.deleteNote(id)

    suspend fun recordReadingVisit(
        key: String,
        contentType: ContentType,
        itemId: String,
        title: String,
        progressLabel: String,
        route: String
    ) {
        dao.upsertReadingHistory(
            ReadingHistoryEntity(
                key = key,
                contentType = contentType.arabicLabel,
                itemId = itemId,
                title = title,
                progressLabel = progressLabel,
                route = route
            )
        )
        prefsManager.updateLastRead(route = route, title = title, subtitle = progressLabel)
    }

    suspend fun saveBookProgress(
        bookId: String,
        chapterIndex: Int,
        pageIndex: Int,
        flatPage: Int,
        totalPages: Int
    ) {
        dao.upsertBookProgress(
            BookProgressEntity(
                bookId = bookId,
                currentChapterIndex = chapterIndex,
                currentPageIndex = pageIndex,
                flatPageNumber = flatPage,
                totalPages = totalPages
            )
        )
    }

    suspend fun toggleJourneyStep(journeyId: String, stepId: String, completed: Boolean) {
        dao.upsertJourneyProgress(
            JourneyProgressEntity(
                stepId = stepId,
                journeyId = journeyId,
                isCompleted = completed
            )
        )
    }

    suspend fun submitErrorReport(reference: String, category: String, details: String) {
        dao.insertErrorReport(
            ErrorReportEntity(
                contentReference = reference,
                issueCategory = category,
                details = details
            )
        )
    }

    suspend fun clearAllLocalUserData() {
        dao.clearFavorites()
        dao.clearBookmarks()
        dao.clearNotes()
        dao.clearHistory()
        dao.clearBookProgress()
        dao.clearJourneyProgress()
        dao.clearErrorReports()
        prefsManager.resetAll()
    }

    // Preferences updates
    suspend fun setAppThemeMode(mode: AppThemeMode) = prefsManager.setAppThemeMode(mode)
    suspend fun setReadingSurface(surface: ReadingSurfaceMode) = prefsManager.setReadingSurface(surface)
    suspend fun setFontOption(option: ReadingFontOption) = prefsManager.setFontOption(option)
    suspend fun setFontSize(sizeSp: Float) = prefsManager.setFontSize(sizeSp)
    suspend fun setLineSpacing(multiplier: Float) = prefsManager.setLineSpacing(multiplier)
    suspend fun setDistractionFree(enabled: Boolean) = prefsManager.setDistractionFree(enabled)
    suspend fun setSelectedQiraat(imamId: String, rawiId: String) = prefsManager.setSelectedQiraat(imamId, rawiId)

    fun buildDailySpotlight(): DailySpotlight {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        val greeting = when (hour) {
            in 4..11 -> "أصبحنا وأصبح الملك لله، صباح الخير والبركة"
            in 12..16 -> "السلام عليكم ورحمة الله وبركاته، طاب يومكم بذكر الله"
            in 17..20 -> "أمسينا وأمسى الملك لله، مساء السكينة والطمأنينة"
            else -> "طابت ليلتكم بذكر الله وتلاوة كتابه"
        }

        val (hijri, gregorian) = LibraryJourneysAndCalendarData.currentHijriAndGregorian()

        val spotlightVerses = listOf(
            Triple("فَإِنَّ مَعَ الْعُسْرِ يُسْرًا * إِنَّ مَعَ الْعُسْرِ يُسْرًا", "سورة الشرح: 5-6", 94),
            Triple("وَوَجَدَكَ ضَالًّا فَهَدَىٰ * وَوَجَدَكَ عَائِلًا فَأَغْنَىٰ", "سورة الضحى: 7-8", 93),
            Triple("اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ", "سورة البقرة: 255", 2),
            Triple("إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "سورة الفاتحة: 5", 1)
        )
        val verse = spotlightVerses[dayOfYear % spotlightVerses.size]

        val hadith = HadithAndSunnahData.hadiths[dayOfYear % HadithAndSunnahData.hadiths.size]

        val wisdoms = listOf(
            "«لو ما أنزل الله حجة على خلقه إلا سورة العصر لكفتهم»" to "الإمام الشافعي رحمه الله — تفسير ابن كثير",
            "«القلب في سيره إلى الله كالطائر؛ المحبة رأسه، والخوف والرجاء جناحاه»" to "الإمام ابن القيم — مدارج السالكين",
            "«من أصلح سريرته أصلح الله علانيته، ومن أصلح ما بينه وبين الله أصلح الله ما بينه وبين الناس»" to "من مأثور أقوال السلف الصالح — جامع العلوم والحكم"
        )
        val wisdom = wisdoms[dayOfYear % wisdoms.size]

        return DailySpotlight(
            greeting = greeting,
            hijriDateFormatted = hijri.formatted,
            gregorianDateFormatted = gregorian,
            ayahText = verse.first,
            ayahSource = verse.second,
            ayahSurahNumber = verse.third,
            hadithText = hadith.textArabic,
            hadithSource = "${hadith.collectionTitle} (${hadith.hadithNumber})",
            hadithGrade = hadith.grade.arabicLabel,
            hadithId = hadith.id,
            wisdomText = wisdom.first,
            wisdomSource = wisdom.second
        )
    }

    fun searchAllContent(rawQuery: String): List<SearchResultItem> {
        val query = normalizeArabic(rawQuery)
        if (query.length < 2) return emptyList()

        val results = mutableListOf<SearchResultItem>()

        // 1. Surahs & Ayat
        QuranSurahsCatalog.allSurahs.forEach { surah ->
            if (normalizeArabic(surah.nameArabic).contains(query) ||
                surah.nameEnglish.lowercase().contains(query.lowercase()) ||
                normalizeArabic(surah.virtueSummary).contains(query)
            ) {
                results.add(
                    SearchResultItem(
                        id = "surah_${surah.number}",
                        contentType = ContentType.AYAH,
                        title = "سورة ${surah.nameArabic} (${surah.revelationType.arabicLabel})",
                        snippet = "${surah.ayahCount} آية — ${surah.virtueSummary}",
                        source = "القرآن الكريم • جزء ${surah.startJuz}",
                        route = "surah_reader/${surah.number}"
                    )
                )
            }
        }
        QuranVerifiedTexts.getAllBundledVerses().forEach { ayah ->
            if (normalizeArabic(ayah.textUthmani).contains(query)) {
                val surahName = QuranSurahsCatalog.allSurahs.firstOrNull { it.number == ayah.surahNumber }?.nameArabic ?: ""
                results.add(
                    SearchResultItem(
                        id = "ayah_${ayah.surahNumber}_${ayah.ayahNumber}",
                        contentType = ContentType.AYAH,
                        title = "سورة $surahName — آية ${ayah.ayahNumber}",
                        snippet = ayah.textUthmani,
                        source = "القرآن الكريم (ص ${ayah.pageNumber})",
                        route = "surah_reader/${ayah.surahNumber}"
                    )
                )
            }
        }

        // 2. Qiraat
        QiraatAndTafsirData.tenImams.forEach { imam ->
            if (normalizeArabic(imam.nameArabic).contains(query) ||
                imam.rawis.any { normalizeArabic(it.nameArabic).contains(query) }
            ) {
                results.add(
                    SearchResultItem(
                        id = "qiraat_${imam.id}",
                        contentType = ContentType.QIRAAT,
                        title = "${imam.nameArabic} (${imam.rawis.joinToString(" و ") { it.nameArabic }})",
                        snippet = imam.rawis.firstOrNull()?.usulRules?.firstOrNull().orEmpty(),
                        source = "القراءات العشر المتواترة",
                        route = "qiraat"
                    )
                )
            }
        }
        QiraatAndTafsirData.documentedDifferences.forEach { diff ->
            if (normalizeArabic(diff.wordOrPhraseHafs).contains(query) ||
                normalizeArabic(diff.variantReading).contains(query) ||
                normalizeArabic(diff.readersDescription).contains(query)
            ) {
                results.add(
                    SearchResultItem(
                        id = diff.id,
                        contentType = ContentType.QIRAAT,
                        title = "قراءة: ${diff.wordOrPhraseHafs} / ${diff.variantReading}",
                        snippet = diff.readersDescription,
                        source = "${diff.surahName} (${diff.ayahNumber}) • ${diff.scientificSource}",
                        route = "qiraat"
                    )
                )
            }
        }

        // 3. Tafsir & Sciences
        QiraatAndTafsirData.tafsirEntries.forEach { tafsir ->
            if (normalizeArabic(tafsir.text).contains(query) || normalizeArabic(tafsir.bookId.title).contains(query)) {
                results.add(
                    SearchResultItem(
                        id = tafsir.id,
                        contentType = ContentType.TAFSIR,
                        title = "${tafsir.bookId.title} — سورة ${tafsir.surahNumber} (${tafsir.ayahRange})",
                        snippet = tafsir.text,
                        source = "${tafsir.bookId.author} (${tafsir.volumePage})",
                        route = "tafsir"
                    )
                )
            }
        }
        QiraatAndTafsirData.quranSciences.forEach { sci ->
            if (normalizeArabic(sci.title).contains(query) || normalizeArabic(sci.content).contains(query)) {
                results.add(
                    SearchResultItem(
                        id = sci.id,
                        contentType = ContentType.TAFSIR,
                        title = sci.title,
                        snippet = sci.content,
                        source = sci.source,
                        route = "tafsir"
                    )
                )
            }
        }

        // 4. Hadith
        HadithAndSunnahData.hadiths.forEach { h ->
            if (normalizeArabic(h.textArabic).contains(query) ||
                normalizeArabic(h.narrator).contains(query) ||
                normalizeArabic(h.collectionTitle).contains(query) ||
                normalizeArabic(h.topicTag).contains(query) ||
                normalizeArabic(h.commentary).contains(query)
            ) {
                results.add(
                    SearchResultItem(
                        id = h.id,
                        contentType = ContentType.HADITH,
                        title = "${h.collectionTitle} (${h.hadithNumber}) — ${h.topicTag}",
                        snippet = h.textArabic,
                        source = "${h.narrator} • ${h.grade.arabicLabel}",
                        route = "hadith_detail/${h.id}"
                    )
                )
            }
        }

        // 5. Sunnah
        HadithAndSunnahData.sunnahCategories.forEach { cat ->
            cat.items.forEach { item ->
                if (normalizeArabic(cat.title).contains(query) ||
                    normalizeArabic(item.title).contains(query) ||
                    normalizeArabic(item.description).contains(query)
                ) {
                    results.add(
                        SearchResultItem(
                            id = item.id,
                            contentType = ContentType.SUNNAH,
                            title = "${cat.title}: ${item.title}",
                            snippet = item.description,
                            source = item.source,
                            route = "sunnah"
                        )
                    )
                }
            }
        }

        // 6. Seerah
        SeerahAndProphetsData.seerahEvents.forEach { ev ->
            if (normalizeArabic(ev.title).contains(query) || normalizeArabic(ev.detailedText).contains(query)) {
                results.add(
                    SearchResultItem(
                        id = ev.id,
                        contentType = ContentType.SEERAH,
                        title = ev.title,
                        snippet = ev.summary,
                        source = "${ev.periodLabel} • ${ev.sources}",
                        route = "seerah"
                    )
                )
            }
        }

        // 7. Prophets
        SeerahAndProphetsData.prophets.forEach { p ->
            if (normalizeArabic(p.nameArabic).contains(query) ||
                normalizeArabic(p.intro).contains(query) ||
                normalizeArabic(p.titleHonorific).contains(query)
            ) {
                results.add(
                    SearchResultItem(
                        id = p.id,
                        contentType = ContentType.PROPHET,
                        title = "${p.nameArabic} — ${p.titleHonorific}",
                        snippet = p.intro,
                        source = p.sourcesAndDistinction,
                        route = "prophets"
                    )
                )
            }
        }

        // 8. Companions
        CompanionsHistoryAndAdhkarData.companionStories.forEach { c ->
            if (normalizeArabic(c.name).contains(query) || normalizeArabic(c.storyText).contains(query)) {
                results.add(
                    SearchResultItem(
                        id = c.id,
                        contentType = ContentType.COMPANION,
                        title = c.name,
                        snippet = c.storyText,
                        source = "${c.category.title} • ${c.sources}",
                        route = "companions"
                    )
                )
            }
        }

        // 9. Books
        LibraryJourneysAndCalendarData.books.forEach { b ->
            if (normalizeArabic(b.title).contains(query) ||
                normalizeArabic(b.author).contains(query) ||
                normalizeArabic(b.briefDescription).contains(query) ||
                b.chapters.any { normalizeArabic(it.title).contains(query) || it.pages.any { p -> normalizeArabic(p).contains(query) } }
            ) {
                results.add(
                    SearchResultItem(
                        id = b.id,
                        contentType = ContentType.BOOK,
                        title = b.title,
                        snippet = b.briefDescription,
                        source = "${b.author} • ${b.category.title}",
                        route = "book_reader/${b.id}"
                    )
                )
            }
        }

        // 10. Adhkar
        CompanionsHistoryAndAdhkarData.adhkarList.forEach { d ->
            if (normalizeArabic(d.text).contains(query) ||
                normalizeArabic(d.category.title).contains(query) ||
                normalizeArabic(d.virtue).contains(query)
            ) {
                results.add(
                    SearchResultItem(
                        id = d.id,
                        contentType = ContentType.DHIKR,
                        title = d.category.title,
                        snippet = d.text,
                        source = d.source,
                        route = "adhkar"
                    )
                )
            }
        }

        // 11. History
        CompanionsHistoryAndAdhkarData.historyArticles.forEach { h ->
            if (normalizeArabic(h.title).contains(query) || normalizeArabic(h.content).contains(query)) {
                results.add(
                    SearchResultItem(
                        id = h.id,
                        contentType = ContentType.HISTORY,
                        title = h.title,
                        snippet = h.content,
                        source = "${h.classification.arabicLabel} • ${h.sources}",
                        route = "history"
                    )
                )
            }
        }

        return results.take(80)
    }

    companion object {
        private val DIACRITICS_REGEX = Regex("[\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]")

        fun normalizeArabic(input: String): String {
            return DIACRITICS_REGEX.replace(input, "")
                .replace('أ', 'ا')
                .replace('إ', 'ا')
                .replace('آ', 'ا')
                .replace('ٱ', 'ا')
                .replace('ى', 'ي')
                .replace('ة', 'ه')
                .trim()
                .lowercase()
        }
    }
}
