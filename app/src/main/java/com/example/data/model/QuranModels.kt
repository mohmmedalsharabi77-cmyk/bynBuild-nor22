package com.example.data.model

enum class RevelationType(val arabicLabel: String) {
    MAKKI("مكية"),
    MADANI("مدنية")
}

data class SurahMeta(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val revelationType: RevelationType,
    val ayahCount: Int,
    val startJuz: Int,
    val startPage: Int,
    val virtueSummary: String,
    val virtueGrade: String
)

data class AyahEntry(
    val surahNumber: Int,
    val ayahNumber: Int,
    val textUthmani: String,
    val juzNumber: Int,
    val hizbNumber: Int,
    val pageNumber: Int,
    val waqfNotes: String? = null
)

data class JuzMeta(
    val number: Int,
    val nameArabic: String,
    val startSurah: Int,
    val startAyah: Int,
    val endSurah: Int,
    val endAyah: Int,
    val startPage: Int
)

data class HizbRubMeta(
    val hizbNumber: Int,
    val quarterIndex: Int, // 1..4
    val label: String,
    val startSurah: Int,
    val startAyah: Int
)

data class QiraatRawi(
    val id: String,
    val nameArabic: String,
    val scholarBio: String,
    val usulRules: List<String>,
    val scholarlySource: String
)

data class QiraatImam(
    val number: Int,
    val id: String,
    val nameArabic: String,
    val city: String,
    val deathYearHijri: String,
    val rawis: List<QiraatRawi>
)

data class QiraatDifferenceExample(
    val id: String,
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val wordOrPhraseHafs: String,
    val variantReading: String,
    val readersDescription: String,
    val explanation: String,
    val scientificSource: String
)

enum class TafsirBookId(
    val id: String,
    val title: String,
    val author: String,
    val shortDescription: String
) {
    MUYASSAR("muyassar", "التفسير الميسر", "نخبة من العلماء (مجمع الملك فهد)", "تفسير ميسر واضح العبارة مطابق لطبعة مجمع الملك فهد"),
    SAADI("saadi", "تيسير الكريم الرحمن", "الشيخ عبد الرحمن بن ناصر السعدي", "تفسير تربوي رصين يجمع بين المعنى والفوائد الإيمانية"),
    IBN_KATHIR("ibn_kathir", "تفسير القرآن العظيم", "الحافظ عماد الدين إسماعيل بن كثير", "أشهر تفاسير القرآن بالمأثور والحديث والآثار"),
    QURTUBI("qurtubi", "الجامع لأحكام القرآن", "الإمام أبو عبد الله محمد بن أحمد القرطبي", "مرجع موسوعي في أحكام القرآن واللغة والاستنباطات الفقهية"),
    TABARI("tabari", "جامع البيان عن تأويل آي القرآن", "الإمام أبو جعفر محمد بن جرير الطبري", "أم كتب التفسير بالمأثور وأصل التفسير المسند")
}

data class TafsirEntry(
    val id: String,
    val bookId: TafsirBookId,
    val surahNumber: Int,
    val ayahRange: String,
    val text: String,
    val volumePage: String
)

enum class QuranScienceCategory(val id: String, val title: String, val subtitle: String) {
    ASBAB_NUZUL("asbab", "أسباب النزول", "المناسبات والوقائع الموثقة لنزول الآيات"),
    MAKKI_MADANI("makki_madani", "المكي والمدني", "ضوابط التمييز وخصائص السور المكية والمدنية"),
    MUHKAM_MUTASHABIH("muhkam", "المحكم والمتشابه", "منهج الراسخين في العلم لفهم الآيات"),
    NASIKH_MANSUKH("nasikh", "الناسخ والمنسوخ", "بيان النسخ المجمع عليه في القرآن وعلومه"),
    GHARIB("gharib", "غريب القرآن", "شرح الألفاظ القرآنية الدقيقة بلغة العرب"),
    IRAB("irab", "إعراب القرآن", "نماذج إعرابية موثقة لآيات من السور"),
    FADAIL("fadail", "فضائل السور والآيات", "تمييز الفضائل الصحيحة من الأحاديث الضعيفة والموضوعة")
}

data class QuranScienceArticle(
    val id: String,
    val category: QuranScienceCategory,
    val title: String,
    val relatedReference: String,
    val content: String,
    val authenticityNote: String,
    val source: String
)
