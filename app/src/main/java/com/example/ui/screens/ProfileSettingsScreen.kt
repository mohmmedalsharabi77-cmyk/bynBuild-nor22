package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.BookmarkEntity
import com.example.data.local.ErrorReportEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.NoteEntity
import com.example.data.local.OfflinePackEntity
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReadingHistoryEntity
import com.example.ui.components.AuthenticityBadge
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode

@Composable
fun ProfileSettingsScreen(
    prefs: ReaderPreferences,
    favorites: List<FavoriteEntity>,
    bookmarks: List<BookmarkEntity>,
    notes: List<NoteEntity>,
    history: List<ReadingHistoryEntity>,
    offlinePacks: List<OfflinePackEntity>,
    errorReports: List<ErrorReportEntity>,
    onNavigate: (String) -> Unit,
    onSetThemeMode: (AppThemeMode) -> Unit,
    onSetFontSize: (Float) -> Unit,
    onSetFontOption: (ReadingFontOption) -> Unit,
    onSetReadingSurface: (ReadingSurfaceMode) -> Unit,
    onSetLineSpacing: (Float) -> Unit,
    onDeleteNote: (Long) -> Unit,
    onToggleOfflinePack: (OfflinePackEntity) -> Unit,
    onSubmitErrorReport: (String, String, String) -> Unit,
    onClearAllLocalData: () -> Unit
) {
    val context = LocalContext.current
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showErrorReportDialog by remember { mutableStateOf(false) }
    var showClearDataDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("profile_list")
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("حسابي وإعداداتي", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("تخصيص القراءة النصية وإدارة البيانات المحلية دون اتصال", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        // Theme Mode (Day / Night / System)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("المظهر العام للتطبيق", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        AppThemeMode.entries.forEach { mode ->
                            FilterChip(
                                selected = prefs.appThemeMode == mode,
                                onClick = { onSetThemeMode(mode) },
                                label = { Text(mode.arabicLabel) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Reading Typography & Surface Settings
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("إعدادات القراءة والخط العربي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("حجم الخط: ${prefs.fontSizeSp.toInt()} نقطة", style = MaterialTheme.typography.labelLarge)
                    Slider(value = prefs.fontSizeSp, onValueChange = onSetFontSize, valueRange = 14f..32f)

                    Text("تباعد الأسطر: ${String.format("%.1f", prefs.lineSpacingMultiplier)}", style = MaterialTheme.typography.labelLarge)
                    Slider(value = prefs.lineSpacingMultiplier, onValueChange = onSetLineSpacing, valueRange = 1.3f..2.2f)

                    Text("نوع الخط", style = MaterialTheme.typography.labelLarge)
                    ReadingFontOption.entries.forEach { opt ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSetFontOption(opt) }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(opt.arabicLabel, fontFamily = opt.fontFamily, style = MaterialTheme.typography.bodyLarge)
                            FilterChip(selected = prefs.fontOption == opt, onClick = { onSetFontOption(opt) }, label = { Text(if (prefs.fontOption == opt) "مفعل" else "اختيار") })
                        }
                    }

                    Text("خلفية القراءة", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        ReadingSurfaceMode.entries.forEach { s ->
                            FilterChip(
                                selected = prefs.readingSurface == s,
                                onClick = { onSetReadingSurface(s) },
                                label = { Text(s.arabicLabel) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Offline Packs Manager
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.CloudDone, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("إدارة المحتوى والعمل دون إنترنت", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        "حالة الاتصال: وضع القراءة المحلي دون إنترنت نشط بالكامل (100% Offline).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    offlinePacks.forEach { pack ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(pack.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("${pack.sizeLabel} • ${pack.statusNote}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                AuthenticityBadge(label = if (pack.isDownloaded) "متاح" else "معطل")
                            }
                        }
                    }
                }
            }
        }

        // Favorites & Bookmarks & Notes & History
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("المفضلة والعلامات والملاحظات وسجل القراءة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("• المفضلة: ${favorites.size}  • العلامات: ${bookmarks.size}  • الملاحظات: ${notes.size}  • السجل: ${history.size}", style = MaterialTheme.typography.bodySmall)

                    favorites.take(5).forEach { fav ->
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().clickable { onNavigate(fav.route) }
                        ) {
                            Text("${fav.title} (${fav.contentType})", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    if (notes.isNotEmpty()) {
                        Text("أحدث ملاحظاتك:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        notes.take(5).forEach { note ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(note.itemTitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    Text(note.noteText, style = MaterialTheme.typography.bodySmall)
                                }
                                IconButton(onClick = { onDeleteNote(note.id) }) {
                                    Icon(Icons.Filled.DeleteOutline, contentDescription = "حذف الملاحظة")
                                }
                            }
                        }
                    }

                    if (history.isNotEmpty()) {
                        Text("سجل القراءة الأخير:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        history.take(5).forEach { h ->
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { onNavigate(h.route) }.padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(h.title, style = MaterialTheme.typography.bodySmall)
                                Text(h.contentType, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        // Privacy, Error Reporting, About, Delete Local Data
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("الخصوصية والتدقيق العلمي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                    OutlinedButton(
                        onClick = { showErrorReportDialog = true },
                        modifier = Modifier.fillMaxWidth().testTag("report_error_button")
                    ) {
                        Icon(Icons.Filled.BugReport, contentDescription = null, modifier = Modifier.padding(end = 6.dp))
                        Text("الإبلاغ عن خطأ علمي أو نصي (${errorReports.size})")
                    }

                    OutlinedButton(
                        onClick = { showPrivacyDialog = true },
                        modifier = Modifier.fillMaxWidth().testTag("privacy_policy_button")
                    ) {
                        Icon(Icons.Filled.PrivacyTip, contentDescription = null, modifier = Modifier.padding(end = 6.dp))
                        Text("سياسة الخصوصية")
                    }

                    OutlinedButton(
                        onClick = { showAboutDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.Info, contentDescription = null, modifier = Modifier.padding(end = 6.dp))
                        Text("معلومات تطبيق نور الهداية")
                    }

                    Button(
                        onClick = { showClearDataDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.DeleteForever, contentDescription = null, modifier = Modifier.padding(end = 6.dp))
                        Text("حذف البيانات المحلية المحفوظة")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("سياسة الخصوصية — نور الهداية") },
            text = {
                Text(
                    "يحترم تطبيق «نور الهداية» خصوصية المستخدم بشكل كامل:\n\n" +
                        "1. يعمل التطبيق للقراءة النصية محلياً دون الحاجة إلى إنشاء حساب أو تسجيل دخول.\n" +
                        "2. لا يجمع التطبيق أي بيانات شخصية أو موقع جغرافي أو جهات اتصال أو تسجيلات صوتية.\n" +
                        "3. لا يتضمن التطبيق أي برمجيات تتبع أو إعلانات أو مشاركة بيانات مع أطراف خارجية.\n" +
                        "4. جميع المفضلات والعلامات المرجعية والملاحظات وسجل القراءة تُحفظ محلياً على جهازك فقط، ويمكنك حذفها بالكامل في أي وقت من الإعدادات."
                )
            },
            confirmButton = { TextButton(onClick = { showPrivacyDialog = false }) { Text("موافق") } }
        )
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text("نور الهداية (Noor Alhidayah)") },
            text = {
                Text(
                    "الإصدار: 1.0\n" +
                        "الشعار: رحلتك المعرفية في القرآن والسنة والسيرة.\n\n" +
                        "موسوعة إسلامية رقمية للقراءة النصية فقط، ملتزمة بالتوثيق الشرعي والعلمي، وخالية من أي محتوى صوتي أو إعلانات مزعجة."
                )
            },
            confirmButton = { TextButton(onClick = { showAboutDialog = false }) { Text("إغلاق") } }
        )
    }

    if (showErrorReportDialog) {
        var ref by remember { mutableStateOf("") }
        var details by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showErrorReportDialog = false },
            title = { Text("الإبلاغ عن خطأ علمي أو نصي") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("نسعى لأعلى درجات الضبط في النص القرآني والحديثي والمصادر. يمكنك حفظ البلاغ محلياً أو إرساله عبر البريد:", style = MaterialTheme.typography.bodySmall)
                    OutlinedTextField(
                        value = ref,
                        onValueChange = { ref = it },
                        label = { Text("اسم السورة / الحديث / الصفحة") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = details,
                        onValueChange = { details = it },
                        label = { Text("تفاصيل الملاحظة أو التصويب") },
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (ref.isNotBlank() && details.isNotBlank()) {
                        onSubmitErrorReport(ref, "تدقيق علمي ونصي", details)
                        showErrorReportDialog = false
                        Toast.makeText(context, "تم حفظ البلاغ في سجل المراجعة المحلي", Toast.LENGTH_SHORT).show()
                    }
                }) { Text("حفظ البلاغ") }
            },
            dismissButton = {
                TextButton(onClick = { showErrorReportDialog = false }) { Text("إلغاء") }
            }
        )
    }

    if (showClearDataDialog) {
        AlertDialog(
            onDismissRequest = { showClearDataDialog = false },
            title = { Text("تأكيد حذف البيانات المحلية") },
            text = { Text("سيتم حذف جميع المفضلات والعلامات المرجعية والملاحظات وسجل القراءة وتقدم الكتب وإعادة ضبط الإعدادات. هل تود المتابعة؟") },
            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    onClick = {
                        onClearAllLocalData()
                        showClearDataDialog = false
                        Toast.makeText(context, "تم حذف البيانات المحلية بنجاح", Toast.LENGTH_SHORT).show()
                    }
                ) { Text("حذف الكل") }
            },
            dismissButton = {
                TextButton(onClick = { showClearDataDialog = false }) { Text("تراجع") }
            }
        )
    }
}
