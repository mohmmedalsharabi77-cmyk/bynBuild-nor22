package com.example.data.model

enum class SeerahSectionType(val title: String) {
    TIMELINE("التسلسل الزمني للسيرة"),
    WIVES_CHILDREN("أزواجه وأولاده ﷺ"),
    SHAMAIL("الشمائل المحمدية"),
    COMPANIONS("الصحابة حوله ﷺ")
}

data class SeerahEvent(
    val id: String,
    val orderIndex: Int,
    val periodLabel: String,
    val title: String,
    val sectionType: SeerahSectionType,
    val summary: String,
    val detailedText: String,
    val relatedQuran: String,
    val relatedHadith: String,
    val sources: String
)

data class ProphetStory(
    val id: String,
    val orderIndex: Int,
    val nameArabic: String,
    val titleHonorific: String,
    val intro: String,
    val lineageAndStatus: String,
    val sequentialEvents: List<String>,
    val keyStances: List<String>,
    val quranicEvidence: String,
    val authenticHadith: String,
    val lessonsAndMorals: List<String>,
    val sourcesAndDistinction: String
)

enum class CompanionCategory(val title: String) {
    KHULAFA("الخلفاء الراشدون"),
    TEN_PROMISED("العشرة المبشرون بالجنة"),
    SAHABA("قصص الصحابة"),
    SAHABIYAT("قصص الصحابيات"),
    TABIUN("التابعون"),
    SCHOLARS("العلماء والأئمة"),
    PATIENCE("قصص الصبر والثبات"),
    REPENTANCE("قصص التوبة"),
    JUSTICE_MERCY("قصص العدل والرحمة"),
    COURAGE_ALTRUISM("قصص الشجاعة والإيثار")
}

data class CompanionStory(
    val id: String,
    val category: CompanionCategory,
    val name: String,
    val titleOrVirtue: String,
    val storyText: String,
    val keyQuoteOrLesson: String,
    val sources: String
)

enum class HistoryClassification(val arabicLabel: String) {
    AUTHENTIC_NARRATION("رواية صحيحة موثقة"),
    HISTORICAL_RECORD("تاريخ موثق"),
    EDUCATIONAL_LITERARY("قصة تربوية أدبية")
}

enum class HistoryCategory(val title: String) {
    ISLAMIC_HISTORY("التاريخ الإسلامي"),
    CIVILIZATIONS("الحضارات الإسلامية"),
    CONQUESTS("الفتوحات الإسلامية"),
    SCHOLARS("قصص العلماء"),
    REFORMERS("قصص المصلحين"),
    HISTORICAL_EVENTS("الأحداث التاريخية"),
    EDUCATIONAL_STANCES("المواقف التربوية"),
    QURAN_SUNNAH_LESSONS("قصص مستفادة من القرآن والسنة")
}

data class IslamicHistoryArticle(
    val id: String,
    val category: HistoryCategory,
    val title: String,
    val eraLabel: String,
    val classification: HistoryClassification,
    val content: String,
    val lessons: String,
    val sources: String
)
