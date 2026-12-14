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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CompanionsHistoryAndAdhkarData
import com.example.data.content.SeerahAndProphetsData
import com.example.data.model.CompanionCategory
import com.example.data.model.HistoryCategory
import com.example.data.model.HistoryClassification
import com.example.data.model.ProphetStory
import com.example.ui.components.AuthenticityBadge
import com.example.ui.components.IslamicGeometricDivider
import com.example.ui.components.NoorSubScreenTopBar
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright

@Composable
fun SeerahScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "السيرة النبوية الشاملة", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("الخط الزمني التفاعلي للسيرة المباركة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("مرتب زمنياً من النسب والمولد حتى حجة الوداع والوفاة مع ذكر أزواجه وأولاده وشمائله ﷺ.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            items(SeerahAndProphetsData.seerahEvents, key = { it.id }) { ev ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Timeline indicator node
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        ) {
                            Text("${ev.orderIndex}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .size(width = 2.dp, height = 140.dp)
                                .background(GoldBright.copy(alpha = 0.5f))
                        )
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(ev.periodLabel, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Text(ev.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(ev.detailedText, style = MaterialTheme.typography.bodyMedium)
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("القرآن: ${ev.relatedQuran}\nالحديث: ${ev.relatedHadith}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                            }
                            Text("المصادر: ${ev.sources}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProphetsScreen(onBack: () -> Unit) {
    var selectedProphet by remember { mutableStateOf<ProphetStory?>(null) }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "قصص الأنبياء والرسل (25)", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Text(
                        text = "جميع الأنبياء الخمسة والعشرين المذكورين في القرآن الكريم، مع التمييز العلمي الصريح بين الثابت في القرآن والسنة والروايات التاريخية والإسرائيليات.",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            items(SeerahAndProphetsData.prophets, key = { it.id }) { prophet ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                        .clickable { selectedProphet = prophet }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Text("${prophet.orderIndex}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(prophet.nameArabic, style = MaterialTheme.typography.titleMedium, fontFamily = AmiriFontFamily, fontWeight = FontWeight.Bold)
                            Text(prophet.titleHonorific, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                            Text(prophet.intro, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }

    selectedProphet?.let { p ->
        ModalBottomSheet(onDismissRequest = { selectedProphet = null }) {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text(p.nameArabic, style = MaterialTheme.typography.headlineSmall, fontFamily = AmiriFontFamily, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Text(p.titleHonorific, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                    IslamicGeometricDivider()
                }
                item { Text("مقدمة: ${p.intro}", style = MaterialTheme.typography.bodyMedium) }
                item { Text("النسب والمكانة: ${p.lineageAndStatus}", style = MaterialTheme.typography.bodyMedium) }
                item {
                    Text("تسلسل الأحداث والمواقف:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    p.sequentialEvents.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                    p.keyStances.forEach { Text("★ $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary) }
                }
                item {
                    Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Text("الآيات المرتبطة: ${p.quranicEvidence}\nالحديث الصحيح: ${p.authenticHadith}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp))
                    }
                }
                item {
                    Text("الدروس والعبر:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    p.lessonsAndMorals.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                }
                item {
                    AuthenticityBadge(label = "التوثيق والتمييز العلمي")
                    Text(p.sourcesAndDistinction, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}

@Composable
fun CompanionsScreen(onBack: () -> Unit) {
    var selectedCategory by remember { mutableStateOf<CompanionCategory?>(null) }
    val filtered = CompanionsHistoryAndAdhkarData.companionStories.filter {
        selectedCategory == null || it.category == selectedCategory
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "قصص الصحابة والصالحين", onBack = onBack) }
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
                    items(CompanionCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat.title) }
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { story ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(story.category.title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                        Text(story.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(story.titleOrVirtue, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Text(story.storyText, style = MaterialTheme.typography.bodyMedium)
                        Text("العبرة: ${story.keyQuoteOrLesson}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        Text("المصدر: ${story.sources}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun IslamicHistoryScreen(onBack: () -> Unit) {
    var selectedCategory by remember { mutableStateOf<HistoryCategory?>(null) }
    val filtered = CompanionsHistoryAndAdhkarData.historyArticles.filter {
        selectedCategory == null || it.category == selectedCategory
    }

    Scaffold(
        topBar = { NoorSubScreenTopBar(title = "القصص والتاريخ الإسلامي", onBack = onBack) }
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
                    items(HistoryCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat.title) }
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { art ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("${art.category.title} • ${art.eraLabel}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            AuthenticityBadge(
                                label = art.classification.arabicLabel,
                                isWarning = art.classification == HistoryClassification.EDUCATIONAL_LITERARY
                            )
                        }
                        Text(art.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(art.content, style = MaterialTheme.typography.bodyMedium)
                        Text("الدروس المستفادة: ${art.lessons}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        Text("المصادر: ${art.sources}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
