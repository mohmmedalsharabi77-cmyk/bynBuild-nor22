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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.HadithAndSunnahData
import com.example.data.local.FavoriteEntity
import com.example.data.local.NoteEntity
import com.example.data.local.ReaderPreferences
import com.example.data.model.ContentType
import com.example.data.model.HadithEntry
import com.example.data.repository.NoorRepository
import com.example.ui.components.AuthenticityBadge
import com.example.ui.components.IslamicGeometricDivider
import com.example.ui.components.NoorSubScreenTopBar
import com.example.ui.components.TextActionRow
import com.example.ui.components.copyTextWithFeedback
import com.example.ui.components.shareTextWithSource
import com.example.ui.navigation.NoorRoutes
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright

private data class EncyclopediaSectionCard(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun LibraryHubScreen(onNavigate: (String) -> Unit) {
    val sections = listOf(
        EncyclopediaSectionCard("مكتبة الحديث الشريف", "13 ديواناً حديثياً مع الدرجة والتخريج والشرح", Icons.Filled.Star, NoorRoutes.HADITH),
        EncyclopediaSectionCard("قسم السنة النبوية", "أقواله وأفعاله وهديه ﷺ في العبادات والمعاملات", Icons.Filled.Mosque, NoorRoutes.SUNNAH),
        EncyclopediaSectionCard("السيرة النبوية الشاملة", "خط زمني تفاعلي للأحداث وأهل البيت والشمائل", Icons.Filled.Timeline, NoorRoutes.SEERAH),
        EncyclopediaSectionCard("قصص الأنبياء والرسل", "25 نبياً بالآيات والأحاديث الصحيحة وتمييز الروايات", Icons.Filled.HistoryEdu, NoorRoutes.PROPHETS),
        EncyclopediaSectionCard("الصحابة والصالحون", "الخلفاء والعشرة المبشرون والصحابيات والعلماء", Icons.Filled.Groups, NoorRoutes.COMPANIONS),
        EncyclopediaSectionCard("المكتبة والكتب الإسلامية", "12 تصنيفاً من أمهات الكتب التراثية للقراءة الداخلية", Icons.AutoMirrored.Filled.LibraryBooks, NoorRoutes.BOOKS),
        EncyclopediaSectionCard("الأدعية والأذكار", "أذكار الصباح والمساء والنوم والصلاة مع عدّاد ذكي", Icons.Filled.Favorite, NoorRoutes.ADHKAR),
        EncyclopediaSectionCard("التاريخ والقصص الإسلامية", "التاريخ والحضارة والفتوحات بتمييز علمي دقيق", Icons.Filled.Public, NoorRoutes.HISTORY),
        EncyclopediaSectionCard("القراءات العشر المتواترة", "الأئمة العشرة والرواة العشرون والفروق الموثقة", Icons.Filled.AutoAwesome, NoorRoutes.QIRAAT),
        EncyclopediaSectionCard("علوم القرآن والتفسير", "5 تفاسير معتمدة و7 فروع في علوم القرآن", Icons.AutoMirrored.Filled.MenuBook, NoorRoutes.TAFSIR),
        EncyclopediaSectionCard("رحلتي مع المعرفة", "7 مسارات تعليمية منظمة لمتابعة التقدم", Icons.Filled.Explore, NoorRoutes.JOURNEYS),
        EncyclopediaSectionCard("التقويم الإسلامي", "التاريخ الهجري والمناسبات والأيام الفاضلة", Icons.Filled.CalendarMonth, NoorRoutes.CALENDAR)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(22.dp)) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_library_manuscript_1797233734844),
                        contentDescription = "بانر المكتبة الإسلامية",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(150.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .background(Brush.verticalGradient(listOf(Color(0x99073225), Color(0xE60D4A38))))
                    )
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("الموسوعة والمكتبة الشاملة", style = MaterialTheme.typography.headlineSmall, color = GoldBright, fontFamily = AmiriFontFamily, fontWeight = FontWeight.Bold)
                        Text("محتوى نصي موثق في 12 قسماً معرفياً — متاح للقراءة دون إنترنت", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.9f))
                    }
                }
            }
        }

        items(sections) { sec ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                    .clickable { onNavigate(sec.route) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Icon(sec.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(sec.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(sec.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun HadithLibraryScreen(
    onOpenHadith: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedCollectionId by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredHadiths = HadithAndSunnahData.hadiths.filter { h ->
        val matchesBook = selectedCollectionId == null || h.collectionId == selectedCollectionId
        val matchesText = if (searchQuery.isBlank()) true else {
            val q = NoorRepository.normalizeArabic(searchQuery)
            NoorRepository.normalizeArabic(h.textArabic).contains(q) ||
                NoorRepository.normalizeArabic(h.narrator).contains(q) ||
                NoorRepository.normalizeArabic(h.topicTag).contains(q) ||
                NoorRepository.normalizeArabic(h.collectionTitle).contains(q)
        }
        matchesBook && matchesText
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "مكتبة الحديث النبوي", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("ابحث بنص الحديث أو الراوي أو الموضوع أو الكتاب...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Text("دواوين السنة النبوية (13 كتاباً)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCollectionId == null,
                            onClick = { selectedCollectionId = null },
                            label = { Text("الكل (${HadithAndSunnahData.hadiths.size})") }
                        )
                    }
                    items(HadithAndSunnahData.collections) { col ->
                        FilterChip(
                            selected = selectedCollectionId == col.id,
                            onClick = { selectedCollectionId = if (selectedCollectionId == col.id) null else col.id },
                            label = { Text(col.title) }
                        )
                    }
                }
            }

            selectedCollectionId?.let { id ->
                val col = HadithAndSunnahData.collections.firstOrNull { it.id == id }
                if (col != null) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("${col.title} — ${col.author} (ت ${col.deathYear})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(col.description, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            items(filteredHadiths, key = { it.id }) { hadith ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                        .clickable { onOpenHadith(hadith.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${hadith.collectionTitle} • رقم ${hadith.hadithNumber}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            AuthenticityBadge(label = hadith.grade.arabicLabel)
                        }
                        Text(
                            text = hadith.textArabic,
                            style = MaterialTheme.typography.bodyLarge.copy(fontFamily = AmiriFontFamily),
                            maxLines = 4,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text("الراوي: ${hadith.narrator} • ${hadith.topicTag}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun HadithDetailScreen(
    hadithId: String,
    prefs: ReaderPreferences,
    favorites: List<FavoriteEntity>,
    notes: List<NoteEntity>,
    onBack: () -> Unit,
    onToggleFavorite: (HadithEntry) -> Unit,
    onAddNote: (String, String, String) -> Unit,
    onRecordVisit: (String, String) -> Unit
) {
    val context = LocalContext.current
    val hadith = HadithAndSunnahData.hadiths.firstOrNull { it.id == hadithId } ?: HadithAndSunnahData.hadiths.first()
    val favKey = "HADITH:${hadith.id}"
    val isFav = favorites.any { it.key == favKey }
    val itemNotes = notes.filter { it.itemId == hadith.id }
    var noteInput by remember { mutableStateOf("") }

    LaunchedEffect(hadith.id) {
        onRecordVisit("${hadith.collectionTitle} (${hadith.hadithNumber})", "الحديث النبوي — ${hadith.topicTag}")
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "${hadith.collectionTitle} (${hadith.hadithNumber})", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, GoldBright.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(hadith.chapterTitle, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                            AuthenticityBadge(label = hadith.grade.arabicLabel)
                        }
                        IslamicGeometricDivider()
                        Text(
                            text = hadith.textArabic,
                            fontFamily = prefs.fontOption.fontFamily,
                            fontSize = prefs.fontSizeSp.sp,
                            lineHeight = (prefs.fontSizeSp * prefs.lineSpacingMultiplier).sp
                        )
                        Text("الصحابي الراوي: ${hadith.narrator}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                        TextActionRow(
                            isFavorite = isFav,
                            onToggleFavorite = { onToggleFavorite(hadith) },
                            onCopy = {
                                copyTextWithFeedback(
                                    context,
                                    "حديث نبوي",
                                    "${hadith.textArabic}\n[الراوي: ${hadith.narrator} — ${hadith.collectionTitle} (${hadith.hadithNumber}) — الدرجة: ${hadith.grade.arabicLabel}]"
                                )
                            },
                            onShare = {
                                shareTextWithSource(
                                    context,
                                    "${hadith.collectionTitle} (${hadith.hadithNumber})",
                                    "${hadith.textArabic}\n[الراوي: ${hadith.narrator} • ${hadith.takhrijSources} • الدرجة: ${hadith.grade.arabicLabel}]"
                                )
                            }
                        )
                    }
                }
            }

            item {
                DetailInfoCard("التخريج والمصادر", hadith.takhrijSources)
            }
            item {
                DetailInfoCard("شرح الحديث", hadith.commentary)
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("الفوائد المستنبطة", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        hadith.derivedBenefits.forEach { b ->
                            Text("• $b", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("ملاحظاتك وفوائدك الشخصية", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        itemNotes.forEach { n ->
                            Text("• ${n.noteText}", style = MaterialTheme.typography.bodySmall)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = noteInput,
                                onValueChange = { noteInput = it },
                                placeholder = { Text("سجّل فائدة من الحديث...") },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            Button(onClick = {
                                if (noteInput.isNotBlank()) {
                                    onAddNote(hadith.id, "${hadith.collectionTitle} (${hadith.hadithNumber})", noteInput)
                                    noteInput = ""
                                }
                            }) { Text("حفظ") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailInfoCard(title: String, body: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun SunnahScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "مكتبة السنة النبوية", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(HadithAndSunnahData.sunnahCategories) { cat ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(cat.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(cat.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        IslamicGeometricDivider()
                        cat.items.forEach { item ->
                            Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(item.description, style = MaterialTheme.typography.bodyMedium)
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("الدليل: ${item.legalEvidence}\nالمصدر: ${item.source}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
