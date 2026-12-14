package com.example.data.model

enum class ContentType(val arabicLabel: String) {
    AYAH("القرآن الكريم"),
    QIRAAT("القراءات العشر"),
    TAFSIR("التفسير وعلوم القرآن"),
    HADITH("الحديث النبوي"),
    SUNNAH("السنة النبوية"),
    SEERAH("السيرة النبوية"),
    PROPHET("قصص الأنبياء"),
    COMPANION("الصحابة والصالحون"),
    BOOK("المكتبة والكتب"),
    DHIKR("الأدعية والأذكار"),
    HISTORY("التاريخ والقصص")
}

data class SearchResultItem(
    val id: String,
    val contentType: ContentType,
    val title: String,
    val snippet: String,
    val source: String,
    val route: String
)

data class DailySpotlight(
    val greeting: String,
    val hijriDateFormatted: String,
    val gregorianDateFormatted: String,
    val ayahText: String,
    val ayahSource: String,
    val ayahSurahNumber: Int,
    val hadithText: String,
    val hadithSource: String,
    val hadithGrade: String,
    val hadithId: String,
    val wisdomText: String,
    val wisdomSource: String
)
