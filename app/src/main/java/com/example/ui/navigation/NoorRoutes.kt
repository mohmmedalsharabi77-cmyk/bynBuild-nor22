package com.example.ui.navigation

object NoorRoutes {
    const val HOME = "home"
    const val QURAN = "quran"
    const val LIBRARY = "library"
    const val SEARCH = "search"
    const val PROFILE = "profile"

    const val SURAH_READER = "surah_reader/{surahNumber}"
    const val QIRAAT = "qiraat"
    const val TAFSIR = "tafsir"
    const val HADITH = "hadith"
    const val HADITH_DETAIL = "hadith_detail/{hadithId}"
    const val SUNNAH = "sunnah"
    const val SEERAH = "seerah"
    const val PROPHETS = "prophets"
    const val COMPANIONS = "companions"
    const val BOOKS = "books"
    const val BOOK_READER = "book_reader/{bookId}"
    const val ADHKAR = "adhkar"
    const val HISTORY = "history"
    const val JOURNEYS = "journeys"
    const val CALENDAR = "calendar"

    fun surahReader(surahNumber: Int) = "surah_reader/$surahNumber"
    fun hadithDetail(hadithId: String) = "hadith_detail/$hadithId"
    fun bookReader(bookId: String) = "book_reader/$bookId"

    val bottomNavRoutes = setOf(HOME, QURAN, LIBRARY, SEARCH, PROFILE)
}
