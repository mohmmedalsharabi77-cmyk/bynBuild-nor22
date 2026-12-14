package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.QiraatAndTafsirData
import com.example.data.content.QuranSurahsCatalog
import com.example.data.content.QuranVerifiedTexts
import com.example.data.local.BookmarkEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.NoteEntity
import com.example.data.local.ReaderPreferences
import com.example.data.model.AyahEntry
import com.example.data.model.ContentType
import com.example.data.model.QuranScienceCategory
import com.example.data.model.TafsirBookId
import com.example.data.repository.NoorRepository
import com.example.ui.components.AuthenticityBadge
import com.example.ui.components.AyahNumberMedallion
import com.example.ui.components.IslamicGeometricDivider
import com.example.ui.components.NoorSubScreenTopBar
import com.example.ui.components.ReaderAppearanceSheet
import com.example.ui.components.TextActionRow
import com.example.ui.components.copyTextWithFeedback
import com.example.ui.components.shareTextWithSource
import com.example.ui.navigation.NoorRoutes
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import com.example.ui.theme.SepiaBackground
import com.example.ui.theme.SepiaSurface
import com.example.ui.theme.SepiaText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranHubScreen(
    bookmarks: List<BookmarkEntity>,
    prefs: ReaderPreferences,
    onNavigate: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchSurah by remember { mutableStateOf("") }
    var showJumpDialog by remember { mutableStateOf(false) }

    val selectedImam = QiraatAndTafsirData.tenImams.firstOrNull { it.id == prefs.selectedQiraatImamId }
        ?: QiraatAndTafsirData.tenImams[4]
    val selectedRawi = selectedImam.rawis.firstOrNull { it.id == prefs.selectedQiraatRawiId }
        ?: selectedImam.rawis.last()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("القرآن الكريم", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("الرواية المختارة: ${selectedRawi.nameArabic}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { showJumpDialog = true }) {
                        Icon(Icons.Filled.Navigation, contentDescription = null, modifier = Modifier.padding(end = 4.dp))
                        Text("انتقال سريع")
                    }
                }
            }

            // Quick Feature Cards: Ten Qiraat & Tafsir
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("open_qiraat_card")
                        .clickable { onNavigate(NoorRoutes.QIRAAT) }
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Column {
                            Text("القراءات العشر", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("10 أئمة • 20 راوياً", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("open_tafsir_card")
                        .clickable { onNavigate(NoorRoutes.TAFSIR) }
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
                        Column {
                            Text("التفسير والعلوم", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("5 تفاسير و7 علوم", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            OutlinedTextField(
                value = searchSurah,
                onValueChange = { searchSurah = it },
                placeholder = { Text("ابحث عن اسم السورة أو رقمها...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }

        val tabs = listOf("السور (114)", "الأجزاء (30)", "الأحزاب", "العلامات")
        SecondaryTabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1) }
                )
            }
        }

        when (selectedTab) {
            0 -> {
                val filtered = QuranSurahsCatalog.allSurahs.filter { s ->
                    if (searchSurah.isBlank()) true
                    else {
                        val n = NoorRepository.normalizeArabic(searchSurah)
                        NoorRepository.normalizeArabic(s.nameArabic).contains(n) ||
                            s.number.toString() == searchSurah.trim() ||
                            s.nameEnglish.lowercase().contains(searchSurah.trim().lowercase())
                    }
                }
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.number }) { surah ->
                        val isFullBundled = QuranVerifiedTexts.isFullSurahBundled(surah.number)
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                                .clickable { onNavigate(NoorRoutes.surahReader(surah.number)) }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    AyahNumberMedallion(number = surah.number)
                                    Column {
                                        Text(
                                            text = "سورة ${surah.nameArabic}",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontFamily = AmiriFontFamily,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "${surah.revelationType.arabicLabel} • ${surah.ayahCount} آية • جزء ${surah.startJuz} • ص ${surah.startPage}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                AuthenticityBadge(
                                    label = if (isFullBundled) "نص كامل مشكول" else "بطاقة وفهرس",
                                    isWarning = !isFullBundled
                                )
                            }
                        }
                    }
                }
            }
            1 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(QuranSurahsCatalog.allAjza, key = { it.number }) { juz ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                                .clickable { onNavigate(NoorRoutes.surahReader(juz.startSurah)) }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(juz.nameArabic, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text("من سورة ${juz.startSurah} آية ${juz.startAyah} إلى سورة ${juz.endSurah} آية ${juz.endAyah}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text("ص ${juz.startPage}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
            2 -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(QuranSurahsCatalog.sampleAhzabAndRubs) { hizb ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                                .clickable { onNavigate(NoorRoutes.surahReader(hizb.startSurah)) }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(hizb.label, style = MaterialTheme.typography.titleSmall)
                                Text("فتح", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
            3 -> {
                val quranBookmarks = bookmarks.filter { it.contentType == ContentType.AYAH.arabicLabel }
                if (quranBookmarks.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("لا توجد علامات مرجعية قرآنية محفوظة بعد. اضغط على أي آية أثناء القراءة لحفظ علامة مرجعية.", textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(quranBookmarks, key = { it.key }) { bm ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                                    .clickable { onNavigate(bm.route) }
                            ) {
                                Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Column {
                                        Text(bm.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(bm.locationLabel, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showJumpDialog) {
        var pageInput by remember { mutableStateOf("1") }
        var surahInput by remember { mutableStateOf("1") }
        AlertDialog(
            onDismissRequest = { showJumpDialog = false },
            title = { Text("الانتقال السريع في المصحف") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = surahInput,
                        onValueChange = { surahInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text("رقم السورة (1 - 114)") },
                        singleLine = true
                    )
                    Button(
                        onClick = {
                            val num = surahInput.toIntOrNull()?.coerceIn(1, 114) ?: 1
                            showJumpDialog = false
                            onNavigate(NoorRoutes.surahReader(num))
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("انتقال إلى السورة") }

                    OutlinedTextField(
                        value = pageInput,
                        onValueChange = { pageInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text("رقم الصفحة (1 - 604)") },
                        singleLine = true
                    )
                    OutlinedButton(
                        onClick = {
                            val page = pageInput.toIntOrNull()?.coerceIn(1, 604) ?: 1
                            val targetSurah = QuranSurahsCatalog.findSurahByPage(page)
                            showJumpDialog = false
                            onNavigate(NoorRoutes.surahReader(targetSurah.number))
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("انتقال حسب الصفحة") }
                }
            },
            confirmButton = {
                TextButton(onClick = { showJumpDialog = false }) { Text("إغلاق") }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahReaderScreen(
    surahNumber: Int,
    prefs: ReaderPreferences,
    favorites: List<FavoriteEntity>,
    bookmarks: List<BookmarkEntity>,
    notes: List<NoteEntity>,
    onBack: () -> Unit,
    onNavigateQiraat: () -> Unit,
    onToggleFavorite: (AyahEntry, String) -> Unit,
    onToggleBookmark: (AyahEntry, String) -> Unit,
    onAddNote: (String, String, String) -> Unit,
    onRecordVisit: (String, String) -> Unit,
    onUpdateFontSize: (Float) -> Unit,
    onUpdateLineSpacing: (Float) -> Unit,
    onSelectFont: (ReadingFontOption) -> Unit,
    onSelectSurface: (ReadingSurfaceMode) -> Unit,
    onToggleDistractionFree: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val surah = QuranSurahsCatalog.allSurahs.firstOrNull { it.number == surahNumber }
        ?: QuranSurahsCatalog.allSurahs.first()
    val verses = QuranVerifiedTexts.getVersesForSurah(surah.number)
    val isFullBundled = QuranVerifiedTexts.isFullSurahBundled(surah.number)

    val selectedImam = QiraatAndTafsirData.tenImams.firstOrNull { it.id == prefs.selectedQiraatImamId }
        ?: QiraatAndTafsirData.tenImams[4]
    val selectedRawi = selectedImam.rawis.firstOrNull { it.id == prefs.selectedQiraatRawiId }
        ?: selectedImam.rawis.last()
    val isHafs = selectedRawi.id == "hafs"

    var selectedAyahForSheet by remember { mutableStateOf<AyahEntry?>(null) }
    var showAppearanceSheet by remember { mutableStateOf(false) }

    LaunchedEffect(surah.number) {
        onRecordVisit("سورة ${surah.nameArabic}", "القرآن الكريم — جزء ${surah.startJuz}")
    }

    val surfaceBg = when (prefs.readingSurface) {
        ReadingSurfaceMode.PAPER -> MaterialTheme.colorScheme.background
        ReadingSurfaceMode.SEPIA -> SepiaBackground
        ReadingSurfaceMode.NIGHT -> Color(0xFF0B1512)
    }
    val cardBg = when (prefs.readingSurface) {
        ReadingSurfaceMode.PAPER -> MaterialTheme.colorScheme.surface
        ReadingSurfaceMode.SEPIA -> SepiaSurface
        ReadingSurfaceMode.NIGHT -> Color(0xFF12231D)
    }
    val textColor = when (prefs.readingSurface) {
        ReadingSurfaceMode.PAPER -> MaterialTheme.colorScheme.onSurface
        ReadingSurfaceMode.SEPIA -> SepiaText
        ReadingSurfaceMode.NIGHT -> Color(0xFFEAF2EE)
    }

    Scaffold(
        containerColor = surfaceBg,
        topBar = {
            NoorSubScreenTopBar(
                title = "سورة ${surah.nameArabic}",
                onBack = onBack,
                actions = {
                    IconButton(onClick = { showAppearanceSheet = true }) {
                        Icon(Icons.Filled.Tune, contentDescription = "إعدادات القراءة")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Surah Ornamental Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, GoldBright.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "سُورَةُ ${surah.nameArabic}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontFamily = AmiriFontFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${surah.revelationType.arabicLabel} • ${surah.ayahCount} آية • الجزء ${surah.startJuz} • صفحة ${surah.startPage}",
                            style = MaterialTheme.typography.bodySmall,
                            color = textColor.copy(alpha = 0.75f)
                        )
                        if (!prefs.distractionFree) {
                            IslamicGeometricDivider()
                            Text(
                                text = "الفضل الثابت: ${surah.virtueSummary} (${surah.virtueGrade})",
                                style = MaterialTheme.typography.bodySmall,
                                color = textColor.copy(alpha = 0.85f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Honest Ten Qiraat Banner (Never fake Hafs text as another Riwayah!)
            if (!isHafs) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onNavigateQiraat)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "تنبيه علمي: الرواية المختارة هي ${selectedRawi.nameArabic}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "النص الكامل لهذه السورة برواية ${selectedRawi.nameArabic} غير متوفر محلياً في هذه النسخة، ولا يُعرض نص حفص بديلاً عنه حفاظاً على الأمانة العلمية. يتم أدناه عرض الفروق القرائية الموثقة وأصول الرواية أو الرجوع إلى حفص.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            val diffs = QiraatAndTafsirData.documentedDifferences.filter { it.surahNumber == surah.number }
                            diffs.forEach { d ->
                                Text(
                                    text = "• آية ${d.ayahNumber}: (${d.wordOrPhraseHafs}) ← (${d.variantReading}) — ${d.readersDescription}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }

            // Basmalah (except Surah 9 At-Tawbah and Surah 1 where it's Ayah 1)
            if (isHafs && surah.number != 9 && surah.number != 1 && verses.isNotEmpty()) {
                item {
                    Text(
                        text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = AmiriFontFamily,
                            fontSize = (prefs.fontSizeSp + 2f).sp
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }
            }

            // Ayahs (only shown as full text when Hafs is active, adhering strictly to rule!)
            if (isHafs && verses.isNotEmpty()) {
                items(verses, key = { "${it.surahNumber}:${it.ayahNumber}" }) { ayah ->
                    val favKey = "AYAH:${ayah.surahNumber}:${ayah.ayahNumber}"
                    val isFav = favorites.any { it.key == favKey }
                    val isBm = bookmarks.any { it.key == favKey }

                    Surface(
                        color = cardBg,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                            .clickable { selectedAyahForSheet = ayah }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AyahNumberMedallion(number = ayah.ayahNumber)
                                if (!prefs.distractionFree) {
                                    TextActionRow(
                                        isFavorite = isFav,
                                        isBookmarked = isBm,
                                        onToggleFavorite = { onToggleFavorite(ayah, surah.nameArabic) },
                                        onToggleBookmark = { onToggleBookmark(ayah, surah.nameArabic) },
                                        onCopy = {
                                            copyTextWithFeedback(
                                                context,
                                                "آية قرآنية",
                                                "﴿${ayah.textUthmani}﴾ [سورة ${surah.nameArabic}: ${ayah.ayahNumber}]"
                                            )
                                        },
                                        onShare = {
                                            shareTextWithSource(
                                                context,
                                                "سورة ${surah.nameArabic} - آية ${ayah.ayahNumber}",
                                                "﴿${ayah.textUthmani}﴾\n[سورة ${surah.nameArabic}، الآية: ${ayah.ayahNumber}]"
                                            )
                                        }
                                    )
                                }
                            }
                            Text(
                                text = ayah.textUthmani,
                                fontFamily = prefs.fontOption.fontFamily,
                                fontSize = prefs.fontSizeSp.sp,
                                lineHeight = (prefs.fontSizeSp * prefs.lineSpacingMultiplier).sp,
                                color = textColor,
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (ayah.waqfNotes != null && !prefs.distractionFree) {
                                Text(
                                    text = "تنبيه وقف وابتداء: ${ayah.waqfNotes}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            if (!prefs.distractionFree) {
                                Text(
                                    text = "اضغط لفتح التفسير والملاحظات",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = textColor.copy(alpha = 0.55f)
                                )
                            }
                        }
                    }
                }
            }

            if (isHafs && !isFullBundled) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(Icons.Filled.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (verses.isEmpty()) "النص الكامل لهذه السورة غير مدمج في الحزمة الأساسية" else "مختارات موثقة من السورة",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "حرصاً على سلامة النص القرآني وعدم اختلاق أو بتر أي آية، يتضمن الإصدار الأساسي السور المشكولة المراجعة (الفاتحة وآيات من البقرة وقصار السور من الضحى إلى الناس)، مع إمكانية إضافة حزمة المصحف الكامل الموثقة في التحديثات القادمة.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Ayah Tafsir & Note Bottom Sheet
    selectedAyahForSheet?.let { ayah ->
        var noteText by remember(ayah) { mutableStateOf("") }
        val itemId = "ayah_${ayah.surahNumber}_${ayah.ayahNumber}"
        val itemNotes = notes.filter { it.itemId == itemId }
        val tafsirs = QiraatAndTafsirData.tafsirEntries.filter { it.surahNumber == ayah.surahNumber }

        ModalBottomSheet(onDismissRequest = { selectedAyahForSheet = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "سورة ${surah.nameArabic} — الآية ${ayah.ayahNumber}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "﴿ ${ayah.textUthmani} ﴾",
                    fontFamily = AmiriFontFamily,
                    fontSize = 20.sp,
                    lineHeight = 34.sp
                )
                IslamicGeometricDivider()
                Text("التفسير المتاح من المصادر المعتمدة", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                if (tafsirs.isEmpty()) {
                    Text(
                        text = "التفسير التفصيلي لهذه الآية غير مدمج محلياً بعد؛ راجع قسم التفسير وعلوم القرآن للاطلاع على التفاسير الموثقة المتوفرة.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    tafsirs.forEach { t ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("${t.bookId.title} — ${t.bookId.author} (${t.volumePage})", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text("الآيات: ${t.ayahRange}", style = MaterialTheme.typography.labelSmall)
                                Text(t.text, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                Text("ملاحظاتي الشخصية على الآية", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                itemNotes.forEach { n ->
                    Text("• ${n.noteText}", style = MaterialTheme.typography.bodySmall)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = noteText,
                        onValueChange = { noteText = it },
                        placeholder = { Text("أضف خاطرة أو فائدة...") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    Button(onClick = {
                        if (noteText.isNotBlank()) {
                            onAddNote(itemId, "سورة ${surah.nameArabic} آية ${ayah.ayahNumber}", noteText)
                            noteText = ""
                        }
                    }) {
                        Text("حفظ")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showAppearanceSheet) {
        ReaderAppearanceSheet(
            prefs = prefs,
            onDismiss = { showAppearanceSheet = false },
            onFontSizeChange = onUpdateFontSize,
            onLineSpacingChange = onUpdateLineSpacing,
            onFontSelect = onSelectFont,
            onSurfaceSelect = onSelectSurface,
            onDistractionFreeChange = onToggleDistractionFree
        )
    }
}

@Composable
fun QiraatScreen(
    prefs: ReaderPreferences,
    onSelectQiraat: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val selectedImam = QiraatAndTafsirData.tenImams.firstOrNull { it.id == prefs.selectedQiraatImamId }
        ?: QiraatAndTafsirData.tenImams[4]
    val selectedRawi = selectedImam.rawis.firstOrNull { it.id == prefs.selectedQiraatRawiId }
        ?: selectedImam.rawis.first()

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "القراءات العشر المتواترة", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("اختر القارئ والرواية", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "الاختيار الحالي: ${selectedImam.nameArabic} — رواية ${selectedRawi.nameArabic}. يلتزم التطبيق بعدم عرض نص حفص منسوباً لرواية أخرى عندما لا يتوفر النص المحقق المستقل لتلك الرواية.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            item {
                Text("الأئمة العشرة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(QiraatAndTafsirData.tenImams) { imam ->
                        FilterChip(
                            selected = imam.id == selectedImam.id,
                            onClick = { onSelectQiraat(imam.id, imam.rawis.first().id) },
                            label = { Text("${imam.number}. ${imam.nameArabic.removePrefix("الإمام ")}") }
                        )
                    }
                }
            }

            item {
                Text("الراويان عن ${selectedImam.nameArabic} (${selectedImam.city} • ت ${selectedImam.deathYearHijri})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    selectedImam.rawis.forEach { rawi ->
                        FilterChip(
                            selected = rawi.id == selectedRawi.id,
                            onClick = { onSelectQiraat(selectedImam.id, rawi.id) },
                            label = { Text(rawi.nameArabic) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, GoldBright.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("ترجمة وأصول رواية ${selectedRawi.nameArabic}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(selectedRawi.scholarBio, style = MaterialTheme.typography.bodyMedium)
                        IslamicGeometricDivider()
                        Text("أهم الأصول القرائية:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        selectedRawi.usulRules.forEach { rule ->
                            Text("• $rule", style = MaterialTheme.typography.bodySmall)
                        }
                        Text("المصدر العلمي: ${selectedRawi.scholarlySource}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        if (selectedRawi.id != "hafs") {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "تنبيه التوفر النصي: النص القرآني الكامل برواية ${selectedRawi.nameArabic} غير مدمج حالياً في الملف المحلي؛ وتُعرض أدناه الفروق القرائية الموثقة مع الحفاظ على نص حفص مستقلاً.",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Text("نماذج موثقة للفروق القرائية (الفرش والأصول)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            items(QiraatAndTafsirData.documentedDifferences) { diff ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("سورة ${diff.surahName} — آية ${diff.ayahNumber}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Text("${diff.wordOrPhraseHafs}  ⟷  ${diff.variantReading}", style = MaterialTheme.typography.titleMedium, fontFamily = AmiriFontFamily, fontWeight = FontWeight.Bold)
                        Text(diff.readersDescription, style = MaterialTheme.typography.bodySmall)
                        Text("البيان العلمي: ${diff.explanation}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("التوثيق: ${diff.scientificSource}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TafsirAndSciencesScreen(onBack: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedBook by remember { mutableStateOf(TafsirBookId.MUYASSAR) }
    var selectedScience by remember { mutableStateOf(QuranScienceCategory.ASBAB_NUZUL) }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "علوم القرآن والتفسير", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            SecondaryTabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("مكتبة التفسير (5)") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("علوم القرآن (7)") })
            }

            if (selectedTab == 0) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(TafsirBookId.entries) { book ->
                                FilterChip(
                                    selected = selectedBook == book,
                                    onClick = { selectedBook = book },
                                    label = { Text(book.title) }
                                )
                            }
                        }
                    }
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(selectedBook.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text("المؤلف: ${selectedBook.author}", style = MaterialTheme.typography.labelLarge)
                                Text(selectedBook.shortDescription, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    val entries = QiraatAndTafsirData.tafsirEntries.filter { it.bookId == selectedBook }
                    items(entries) { entry ->
                        val surahName = QuranSurahsCatalog.allSurahs.firstOrNull { it.number == entry.surahNumber }?.nameArabic ?: ""
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("سورة $surahName • الآيات: ${entry.ayahRange}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(entry.text, style = MaterialTheme.typography.bodyMedium)
                                Text("الكتاب: ${entry.bookId.title} • المؤلف: ${entry.bookId.author} • ${entry.volumePage}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(QuranScienceCategory.entries) { cat ->
                                FilterChip(
                                    selected = selectedScience == cat,
                                    onClick = { selectedScience = cat },
                                    label = { Text(cat.title) }
                                )
                            }
                        }
                    }
                    val articles = QiraatAndTafsirData.quranSciences.filter { it.category == selectedScience }
                    items(articles) { art ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(art.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                AuthenticityBadge(label = art.authenticityNote)
                                Text(art.content, style = MaterialTheme.typography.bodyMedium)
                                Text("المصدر: ${art.source}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}
