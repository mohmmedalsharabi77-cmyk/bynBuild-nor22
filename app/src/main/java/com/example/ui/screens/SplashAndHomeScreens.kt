package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.LibraryJourneysAndCalendarData
import com.example.data.local.BookProgressEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.JourneyProgressEntity
import com.example.data.local.NoteEntity
import com.example.data.local.ReaderPreferences
import com.example.data.model.DailySpotlight
import com.example.ui.components.AuthenticityBadge
import com.example.ui.components.IslamicGeometricDivider
import com.example.ui.components.SectionHeaderRow
import com.example.ui.navigation.NoorRoutes
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.EmeraldDarker
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldBright

@Composable
fun NoorSplashOverlay(onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag("splash_overlay")
            .background(
                Brush.verticalGradient(
                    colors = listOf(EmeraldDarker, EmeraldDeep, Color(0xFF062319))
                )
            )
            .clickable(onClick = onDismiss),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_noor_launcher_1797233733257),
                contentDescription = "شعار نور الهداية",
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .border(2.dp, GoldBright, RoundedCornerShape(28.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "نور الهداية",
                style = MaterialTheme.typography.displayLarge,
                color = GoldBright,
                fontFamily = AmiriFontFamily
            )
            Text(
                text = "Noor Alhidayah",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.85f)
            )
            Text(
                text = "رحلتك المعرفية في القرآن والسنة والسيرة",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )
        }
    }
}

private data class QuickShortcut(
    val title: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun HomeScreen(
    spotlight: DailySpotlight,
    prefs: ReaderPreferences,
    favorites: List<FavoriteEntity>,
    notes: List<NoteEntity>,
    bookProgress: List<BookProgressEntity>,
    completedJourneySteps: List<JourneyProgressEntity>,
    onNavigate: (String) -> Unit
) {
    val shortcuts = listOf(
        QuickShortcut("القرآن الكريم", Icons.AutoMirrored.Filled.MenuBook, NoorRoutes.QURAN),
        QuickShortcut("القراءات العشر", Icons.Filled.AutoAwesome, NoorRoutes.QIRAAT),
        QuickShortcut("التفسير والعلوم", Icons.Filled.Psychology, NoorRoutes.TAFSIR),
        QuickShortcut("الحديث الشريف", Icons.Filled.Star, NoorRoutes.HADITH),
        QuickShortcut("السنة النبوية", Icons.Filled.Mosque, NoorRoutes.SUNNAH),
        QuickShortcut("السيرة النبوية", Icons.Filled.Timeline, NoorRoutes.SEERAH),
        QuickShortcut("قصص الأنبياء", Icons.Filled.HistoryEdu, NoorRoutes.PROPHETS),
        QuickShortcut("الأدعية والأذكار", Icons.Filled.Favorite, NoorRoutes.ADHKAR),
        QuickShortcut("المكتبة والكتب", Icons.AutoMirrored.Filled.LibraryBooks, NoorRoutes.BOOKS),
        QuickShortcut("التقويم الهجري", Icons.Filled.CalendarMonth, NoorRoutes.CALENDAR)
    )

    val totalJourneySteps = LibraryJourneysAndCalendarData.knowledgeJourneys.sumOf { it.steps.size }
    val completedCount = completedJourneySteps.count { it.isCompleted }
    val journeyRatio = if (totalJourneySteps > 0) completedCount.toFloat() / totalJourneySteps else 0f

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Hero Header with Dynamic Islamic Greeting & Hijri Date
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_crescent_arch_1797233735168),
                        contentDescription = "بانر نور الهداية",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(195.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(195.dp)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xCC073225),
                                        Color(0xDD0D4A38)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "نور الهداية",
                                style = MaterialTheme.typography.headlineMedium,
                                color = GoldBright,
                                fontFamily = AmiriFontFamily
                            )
                            Surface(
                                color = Color.White.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.clickable { onNavigate(NoorRoutes.CALENDAR) }
                            ) {
                                Text(
                                    text = spotlight.hijriDateFormatted,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                        Text(
                            text = spotlight.greeting,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Text(
                            text = "رحلتك المعرفية في القرآن والسنة والسيرة • ${spotlight.gregorianDateFormatted}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        // 11. Global Search Trigger
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("home_search_button")
                                .clickable { onNavigate(NoorRoutes.SEARCH) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Search,
                                    contentDescription = "البحث الشامل",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "ابحث في الآيات، الأحاديث، القراءات، الكتب، الأنبياء...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // 5. Continue Last Reading Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("continue_reading_card")
                    .clickable { onNavigate(prefs.lastReadRoute) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Bookmark,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                        Column {
                            Text(
                                text = "متابعة آخر قراءة",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                            Text(
                                text = prefs.lastReadTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = prefs.lastReadSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "متابعة",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // 9. Main Section Shortcuts
        item {
            SectionHeaderRow(title = "أقسام الموسوعة الإسلامية", actionLabel = "عرض الكل") {
                onNavigate(NoorRoutes.LIBRARY)
            }
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                items(shortcuts) { item ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        modifier = Modifier
                            .width(104.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                            .clickable { onNavigate(item.route) }
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // 2. Daily Quranic Ayah
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, GoldBright.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                    .clickable { onNavigate(NoorRoutes.surahReader(spotlight.ayahSurahNumber)) }
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "آية اليوم المباركة",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = spotlight.ayahSource,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    IslamicGeometricDivider()
                    Text(
                        text = "﴿ ${spotlight.ayahText} ﴾",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = AmiriFontFamily,
                            lineHeight = 38.sp
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // 3. Daily Prophetic Hadith
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
                    .clickable { onNavigate(NoorRoutes.hadithDetail(spotlight.hadithId)) }
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "حديث اليوم النبوي",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        AuthenticityBadge(label = spotlight.hadithGrade)
                    }
                    Text(
                        text = spotlight.hadithText,
                        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = AmiriFontFamily),
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "المصدر: ${spotlight.hadithSource}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 4. Daily Documented Wisdom
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "حكمة إسلامية موثقة",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = spotlight.wisdomText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = spotlight.wisdomSource,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // 12. Islamic Knowledge Journey Section
        item {
            SectionHeaderRow(title = "رحلتي مع المعرفة", actionLabel = "استعراض المسارات") {
                onNavigate(NoorRoutes.JOURNEYS)
            }
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
                    .clickable { onNavigate(NoorRoutes.JOURNEYS) }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.Explore, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("7 مسارات معرفية متدرجة", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "أكملت $completedCount من $totalJourneySteps محطة معرفية",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { journeyRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }
        }

        // 6. Currently Reading Books
        item {
            SectionHeaderRow(title = "الكتب التي تقرؤها حالياً", actionLabel = "المكتبة") {
                onNavigate(NoorRoutes.BOOKS)
            }
            if (bookProgress.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate(NoorRoutes.BOOKS) }
                ) {
                    Text(
                        text = "لم تبدأ بقراءة كتاب بعد — تصفح 12 قسماً من أمهات الكتب الإسلامية الموثقة",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(bookProgress.take(5)) { bp ->
                        val book = LibraryJourneysAndCalendarData.books.firstOrNull { it.id == bp.bookId }
                        if (book != null) {
                            val pct = ((bp.flatPageNumber.toFloat() / bp.totalPages.coerceAtLeast(1)) * 100).toInt().coerceIn(1, 100)
                            Card(
                                modifier = Modifier
                                    .width(210.dp)
                                    .clickable { onNavigate(NoorRoutes.bookReader(book.id)) },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(book.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(book.author, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                    LinearProgressIndicator(progress = { pct / 100f }, modifier = Modifier.fillMaxWidth())
                                    Text("التقدم: $pct%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. Favorites Preview & 10. Reading Stats
        item {
            SectionHeaderRow(title = "المفضلة وإحصائيات القراءة", actionLabel = "إدارة المفضلة") {
                onNavigate(NoorRoutes.PROFILE)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatMiniCard("المفضلة", "${favorites.size}", Modifier.weight(1f)) { onNavigate(NoorRoutes.PROFILE) }
                StatMiniCard("الملاحظات", "${notes.size}", Modifier.weight(1f)) { onNavigate(NoorRoutes.PROFILE) }
                StatMiniCard("محطات الرحلة", "$completedCount/$totalJourneySteps", Modifier.weight(1f)) { onNavigate(NoorRoutes.JOURNEYS) }
            }
            if (favorites.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                favorites.take(3).forEach { fav ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
                            .clickable { onNavigate(fav.route) }
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(fav.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("${fav.contentType} • ${fav.source}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Icon(Icons.Filled.Favorite, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }

        // 8. Newly Verified Content Highlight
        item {
            SectionHeaderRow(title = "أحدث المحتويات الموثقة")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("موسوعة نور الهداية — الإصدار التأسيسي الموثق", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "• فهرس القرآن الكامل (114 سورة و30 جزءاً) مع جزء عمّ والفاتحة وآية الكرسي مشكولة.\n• نظام القراءات العشر المتواترة (10 أئمة و20 راوياً) مع توثيق الفروق والأصول.\n• 13 ديواناً في الحديث، 25 قصة نبي، السيرة النبوية، والمكتبة الإسلامية دون اتصال.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
