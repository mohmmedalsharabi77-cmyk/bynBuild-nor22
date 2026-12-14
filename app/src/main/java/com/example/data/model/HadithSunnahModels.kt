package com.example.data.model

enum class HadithGrade(val arabicLabel: String) {
    MUTTAFAQ_ALAYH("متفق عليه"),
    SAHIH("صحيح"),
    HASAN("حسن"),
    HASAN_LI_GHAYRIH("حسن لغيره")
}

data class HadithCollection(
    val id: String,
    val title: String,
    val author: String,
    val deathYear: String,
    val description: String,
    val categoryTag: String
)

data class HadithEntry(
    val id: String,
    val collectionId: String,
    val collectionTitle: String,
    val hadithNumber: String,
    val chapterTitle: String,
    val narrator: String,
    val textArabic: String,
    val grade: HadithGrade,
    val takhrijSources: String,
    val commentary: String,
    val derivedBenefits: List<String>,
    val topicTag: String
)

data class SunnahCategory(
    val id: String,
    val title: String,
    val subtitle: String,
    val items: List<SunnahTopicItem>
)

data class SunnahTopicItem(
    val id: String,
    val title: String,
    val description: String,
    val legalEvidence: String,
    val source: String
)
