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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CompanionsHistoryAndAdhkarData
import com.example.data.content.LibraryJourneysAndCalendarData
import com.example.data.local.BookProgressEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.ReaderPreferences
import com.example.data.model.BookCategory
import com.example.data.model.DhikrCategory
import com.example.data.model.DhikrEntry
import com.example.data.model.IslamicBook
import com.example.data.repository.NoorRepository
import com.example.ui.components.AuthenticityBadge
import com.example.ui.components.NoorSubScreenTopBar
import com.example.ui.components.ReaderAppearanceSheet
import com.example.ui.components.TextActionRow
import com.example.ui.components.copyTextWithFeedback
import com.example.ui.components.shareTextWithSource
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.EmeraldDarker
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldBright
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import com.example.ui.theme.SepiaBackground
import com.example.ui.theme.SepiaSurface
import com.example.ui.theme.SepiaText

@Composable
fun BooksLibraryScreen(
    bookProgressList: List<BookProgressEntity>,
    onOpenBook: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf<BookCategory?>(null) }
    val filteredBooks = LibraryJourneysAndCalendarData.books.filter {
        selectedCategory == null || it.category == selectedCategory
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "المكتبة الإسلامية (12 تصنيفاً)", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(selected = selectedCategory == null, onClick = { selectedCategory = null }, label = { Text("الكل") })
                    }
                    items(BookCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat.title) }
                        )
                    }
                }
            }

            items(filteredBooks, key = { it.id }) { book ->
                val progress = bookProgressList.firstOrNull { it.bookId == book.id }
                val coverColors = when (book.coverToneIndex % 3) {
                    0 -> listOf(EmeraldDeep, EmeraldDarker)
                    1 -> listOf(Color(0xFF5D4316), Color(0xFF342409))
                    else -> listOf(Color(0xFF1A3A4A), Color(0xFF0D212B))
                }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
                        .clickable { onOpenBook(book.id) }
                ) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        // Stylized Book Cover
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .width(72.dp)
                                .height(102.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Brush.verticalGradient(coverColors))
                                .border(1.dp, GoldBright.copy(alpha = 0.7f), RoundedCornerShape(10.dp))
                                .padding(6.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = GoldBright, modifier = Modifier.size(30.dp))
                        }

                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(book.category.title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Text(book.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(book.author, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                            Text(book.briefDescription, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text("${book.licenseNote} • ${book.chapters.size} أبواب", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (progress != null) {
                                val pct = (progress.flatPageNumber.toFloat() / progress.totalPages.coerceAtLeast(1)).coerceIn(0f, 1f)
                                LinearProgressIndicator(progress = { pct }, modifier = Modifier.fillMaxWidth().padding(top = 4.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookReaderScreen(
    bookId: String,
    prefs: ReaderPreferences,
    bookProgressList: List<BookProgressEntity>,
    favorites: List<FavoriteEntity>,
    onBack: () -> Unit,
    onSaveBookProgress: (String, Int, Int, Int, Int) -> Unit,
    onToggleFavorite: (IslamicBook) -> Unit,
    onRecordVisit: (String, String) -> Unit,
    onUpdateFontSize: (Float) -> Unit,
    onUpdateLineSpacing: (Float) -> Unit,
    onSelectFont: (ReadingFontOption) -> Unit,
    onSelectSurface: (ReadingSurfaceMode) -> Unit,
    onToggleDistractionFree: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val book = LibraryJourneysAndCalendarData.books.firstOrNull { it.id == bookId } ?: LibraryJourneysAndCalendarData.books.first()
    val saved = bookProgressList.firstOrNull { it.bookId == book.id }

    var chapterIndex by remember(book.id) { mutableIntStateOf(saved?.currentChapterIndex ?: 0) }
    var pageIndex by remember(book.id) { mutableIntStateOf(saved?.currentPageIndex ?: 0) }
    var showToc by remember { mutableStateOf(false) }
    var showAppearance by remember { mutableStateOf(false) }
    var inBookSearch by remember { mutableStateOf("") }

    val safeChapter = book.chapters.getOrElse(chapterIndex) { book.chapters.first() }
    val safePageText = safeChapter.pages.getOrElse(pageIndex) { safeChapter.pages.first() }
    val flatPage = book.chapters.take(chapterIndex).sumOf { it.pages.size } + pageIndex + 1

    LaunchedEffect(chapterIndex, pageIndex) {
        onSaveBookProgress(book.id, chapterIndex, pageIndex, flatPage, book.totalPages)
        onRecordVisit(book.title, "${safeChapter.title} — صفحة $flatPage/${book.totalPages}")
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

    val isFav = favorites.any { it.key == "BOOK:${book.id}" }

    Scaffold(
        containerColor = surfaceBg,
        topBar = {
            NoorSubScreenTopBar(
                title = book.title,
                onBack = onBack,
                actions = {
                    IconButton(onClick = { showToc = true }) {
                        Icon(Icons.AutoMirrored.Filled.List, contentDescription = "فهرس الكتاب")
                    }
                    IconButton(onClick = { showAppearance = true }) {
                        Icon(Icons.Filled.Tune, contentDescription = "إعدادات القراءة")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!prefs.distractionFree) {
                OutlinedTextField(
                    value = inBookSearch,
                    onValueChange = { inBookSearch = it },
                    placeholder = { Text("ابحث داخل هذا الكتاب...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (inBookSearch.isNotBlank()) {
                val q = NoorRepository.normalizeArabic(inBookSearch)
                val matches = book.chapters.flatMapIndexed { cIdx, ch ->
                    ch.pages.mapIndexedNotNull { pIdx, p ->
                        if (NoorRepository.normalizeArabic(p).contains(q) || NoorRepository.normalizeArabic(ch.title).contains(q)) {
                            Triple(cIdx, pIdx, ch.title)
                        } else null
                    }
                }
                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(matches) { (cIdx, pIdx, title) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = cardBg,
                            modifier = Modifier.fillMaxWidth().clickable {
                                chapterIndex = cIdx
                                pageIndex = pIdx
                                inBookSearch = ""
                            }
                        ) {
                            Text("الباب: $title — صفحة ${pIdx + 1}", modifier = Modifier.padding(14.dp), color = textColor)
                        }
                    }
                }
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .border(1.dp, GoldBright.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                ) {
                    LazyColumn(
                        contentPadding = PaddingValues(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(safeChapter.title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Text("صفحة $flatPage من ${book.totalPages} • ${book.author}", style = MaterialTheme.typography.labelSmall, color = textColor.copy(alpha = 0.7f))
                        }
                        item {
                            Text(
                                text = safePageText,
                                fontFamily = prefs.fontOption.fontFamily,
                                fontSize = prefs.fontSizeSp.sp,
                                lineHeight = (prefs.fontSizeSp * prefs.lineSpacingMultiplier).sp,
                                color = textColor
                            )
                        }
                    }
                }

                if (!prefs.distractionFree) {
                    TextActionRow(
                        isFavorite = isFav,
                        onToggleFavorite = { onToggleFavorite(book) },
                        onCopy = { copyTextWithFeedback(context, book.title, "$safePageText\n[${book.title} — ${book.author}]") },
                        onShare = { shareTextWithSource(context, book.title, "$safePageText\n[${book.title} — ${book.author}]") }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        enabled = flatPage > 1,
                        onClick = {
                            if (pageIndex > 0) {
                                pageIndex--
                            } else if (chapterIndex > 0) {
                                chapterIndex--
                                pageIndex = book.chapters[chapterIndex].pages.lastIndex
                            }
                        }
                    ) { Text("الصفحة السابقة") }

                    Button(
                        enabled = flatPage < book.totalPages,
                        onClick = {
                            if (pageIndex < safeChapter.pages.lastIndex) {
                                pageIndex++
                            } else if (chapterIndex < book.chapters.lastIndex) {
                                chapterIndex++
                                pageIndex = 0
                            }
                        }
                    ) { Text("الصفحة التالية") }
                }
            }
        }
    }

    if (showToc) {
        ModalBottomSheet(onDismissRequest = { showToc = false }) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("فهرس الكتاب", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                book.chapters.forEachIndexed { idx, ch ->
                    Surface(
                        color = if (idx == chapterIndex) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().clickable {
                            chapterIndex = idx
                            pageIndex = 0
                            showToc = false
                        }
                    ) {
                        Text(ch.title, modifier = Modifier.padding(14.dp), style = MaterialTheme.typography.titleSmall)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showAppearance) {
        ReaderAppearanceSheet(
            prefs = prefs,
            onDismiss = { showAppearance = false },
            onFontSizeChange = onUpdateFontSize,
            onLineSpacingChange = onUpdateLineSpacing,
            onFontSelect = onSelectFont,
            onSurfaceSelect = onSelectSurface,
            onDistractionFreeChange = onToggleDistractionFree
        )
    }
}

@Composable
fun AdhkarScreen(
    dhikrCounts: Map<String, Int>,
    favorites: List<FavoriteEntity>,
    onIncrementCount: (String, Int) -> Unit,
    onResetCount: (String) -> Unit,
    onToggleFavorite: (DhikrEntry) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf<DhikrCategory?>(null) }
    val filtered = CompanionsHistoryAndAdhkarData.adhkarList.filter {
        selectedCategory == null || it.category == selectedCategory
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "الأدعية والأذكار المأثورة", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(selected = selectedCategory == null, onClick = { selectedCategory = null }, label = { Text("الكل") })
                    }
                    items(DhikrCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat.title) }
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { dhikr ->
                val count = dhikrCounts[dhikr.id] ?: 0
                val isFav = favorites.any { it.key == "DHIKR:${dhikr.id}" }

                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(dhikr.category.title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            AuthenticityBadge(label = "التكرار: ${dhikr.recommendedCount}")
                        }
                        Text(dhikr.text, style = MaterialTheme.typography.bodyLarge.copy(fontFamily = AmiriFontFamily, lineHeight = 32.sp))
                        Text("الفضل: ${dhikr.virtue}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("المصدر: ${dhikr.source}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                Button(
                                    onClick = { onIncrementCount(dhikr.id, dhikr.recommendedCount) },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(if (count >= dhikr.recommendedCount) "مكتمل ($count/${dhikr.recommendedCount})" else "تسبيح ($count/${dhikr.recommendedCount})")
                                }
                                if (count > 0) {
                                    IconButton(onClick = { onResetCount(dhikr.id) }) {
                                        Icon(Icons.Filled.Refresh, contentDescription = "إعادة العد")
                                    }
                                }
                            }
                            TextActionRow(
                                isFavorite = isFav,
                                onToggleFavorite = { onToggleFavorite(dhikr) },
                                onCopy = { copyTextWithFeedback(context, dhikr.category.title, "${dhikr.text}\n[${dhikr.source}]") },
                                onShare = { shareTextWithSource(context, dhikr.category.title, "${dhikr.text}\n[${dhikr.source}]") }
                            )
                        }
                    }
                }
            }
        }
    }
}
