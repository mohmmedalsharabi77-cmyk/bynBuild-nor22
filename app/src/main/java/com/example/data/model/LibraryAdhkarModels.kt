package com.example.data.model

enum class BookCategory(val title: String) {
    HADITH("كتب الحديث"),
    HADITH_SHARH("كتب شروح الحديث"),
    SEERAH("كتب السيرة"),
    AQIDAH("كتب العقيدة"),
    FIQH("كتب الفقه"),
    TAFSIR("كتب التفسير"),
    QURAN_SCIENCES("كتب علوم القرآن"),
    ETHICS("كتب الأخلاق"),
    RAQAIQ("كتب الرقائق والزهد"),
    HISTORY("كتب التاريخ الإسلامي"),
    SHAMAIL("كتب الشمائل والدلائل"),
    ADHKAR("كتب الأذكار والأدعية")
}

data class BookChapter(
    val chapterIndex: Int,
    val title: String,
    val pages: List<String>
)

data class IslamicBook(
    val id: String,
    val title: String,
    val author: String,
    val category: BookCategory,
    val briefDescription: String,
    val licenseNote: String,
    val coverToneIndex: Int,
    val chapters: List<BookChapter>
) {
    val totalPages: Int get() = chapters.sumOf { it.pages.size }
}

enum class DhikrCategory(val title: String) {
    MORNING("أذكار الصباح"),
    EVENING("أذكار المساء"),
    SLEEP("أذكار النوم"),
    WAKE_UP("أذكار الاستيقاظ"),
    PRAYER("أذكار الصلاة"),
    ENTER_EXIT("أذكار الدخول والخروج"),
    QURAN_DUAS("أدعية القرآن"),
    SUNNAH_DUAS("أدعية السنة"),
    PROPHETS_DUAS("أدعية الأنبياء"),
    DISTRESS("أدعية الكرب والهم"),
    ISTIGHFAR("الاستغفار والتوبة")
}

data class DhikrEntry(
    val id: String,
    val category: DhikrCategory,
    val text: String,
    val source: String,
    val virtue: String,
    val recommendedCount: Int
)

data class JourneyStep(
    val stepId: String,
    val order: Int,
    val title: String,
    val subtitle: String,
    val readingContent: String,
    val sourceReference: String,
    val targetRoute: String? = null
)

data class KnowledgeJourney(
    val id: String,
    val title: String,
    val description: String,
    val estimatedReadings: Int,
    val steps: List<JourneyStep>
)

data class HijriMonthInfo(
    val number: Int,
    val nameArabic: String,
    val summary: String,
    val authenticVirtues: String
)

data class IslamicOccasion(
    val id: String,
    val title: String,
    val hijriMonth: Int,
    val hijriDayLabel: String,
    val description: String,
    val authenticGuidance: String,
    val source: String
)
