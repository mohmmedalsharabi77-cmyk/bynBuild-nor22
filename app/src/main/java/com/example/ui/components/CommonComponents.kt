package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.ReaderPreferences
import com.example.ui.theme.GoldBright
import com.example.ui.theme.ReadingFontOption
import com.example.ui.theme.ReadingSurfaceMode
import com.example.ui.theme.SahihBg
import com.example.ui.theme.SahihGreen
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningBg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoorSubScreenTopBar(
    title: String,
    onBack: () -> Unit,
    actions: @Composable () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "العودة"
                )
            }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}

@Composable
fun IslamicGeometricDivider(
    modifier: Modifier = Modifier,
    color: Color = GoldBright.copy(alpha = 0.55f)
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(18.dp)
    ) {
        val midY = size.height / 2f
        val midX = size.width / 2f
        drawLine(color = color, start = Offset(0f, midY), end = Offset(midX - 24f, midY), strokeWidth = 1.5f)
        drawLine(color = color, start = Offset(midX + 24f, midY), end = Offset(size.width, midY), strokeWidth = 1.5f)
        val r = 10f
        drawCircle(color = color, radius = r, center = Offset(midX, midY), style = Stroke(width = 1.8f))
        drawCircle(color = color, radius = 3.5f, center = Offset(midX, midY))
    }
}

@Composable
fun AuthenticityBadge(
    label: String,
    isWarning: Boolean = false,
    modifier: Modifier = Modifier
) {
    val bg = if (isWarning) WarningBg else SahihBg
    val fg = if (isWarning) WarningAmber else SahihGreen
    Surface(
        color = bg,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(
            text = label,
            color = fg,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun SectionHeaderRow(
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        if (actionLabel != null && onAction != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onAction)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun TextActionRow(
    isFavorite: Boolean,
    isBookmarked: Boolean? = null,
    onToggleFavorite: () -> Unit,
    onToggleBookmark: (() -> Unit)? = null,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onReaderSettings: (() -> Unit)? = null
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onToggleFavorite) {
            Icon(
                imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = if (isFavorite) "إزالة من المفضلة" else "إضافة للمفضلة",
                tint = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (isBookmarked != null && onToggleBookmark != null) {
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                    contentDescription = "علامة مرجعية",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        IconButton(onClick = onCopy) {
            Icon(
                imageVector = Icons.Filled.ContentCopy,
                contentDescription = "نسخ النص",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        IconButton(onClick = onShare) {
            Icon(
                imageVector = Icons.Filled.Share,
                contentDescription = "مشاركة النص مع المصدر",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (onReaderSettings != null) {
            IconButton(onClick = onReaderSettings) {
                Icon(
                    imageVector = Icons.Filled.Tune,
                    contentDescription = "إعدادات القراءة",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderAppearanceSheet(
    prefs: ReaderPreferences,
    onDismiss: () -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onLineSpacingChange: (Float) -> Unit,
    onFontSelect: (ReadingFontOption) -> Unit,
    onSurfaceSelect: (ReadingSurfaceMode) -> Unit,
    onDistractionFreeChange: (Boolean) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "تجربة القراءة المتقدمة",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Column {
                Text("حجم الخط: ${prefs.fontSizeSp.toInt()} نقطة", style = MaterialTheme.typography.labelLarge)
                Slider(
                    value = prefs.fontSizeSp,
                    onValueChange = onFontSizeChange,
                    valueRange = 14f..32f
                )
            }

            Column {
                Text("تباعد الأسطر: ${String.format("%.1f", prefs.lineSpacingMultiplier)}", style = MaterialTheme.typography.labelLarge)
                Slider(
                    value = prefs.lineSpacingMultiplier,
                    onValueChange = onLineSpacingChange,
                    valueRange = 1.3f..2.2f
                )
            }

            Text("الخط العربي", style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ReadingFontOption.entries.forEach { option ->
                    val selected = prefs.fontOption == option
                    Surface(
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onFontSelect(option) }
                    ) {
                        Text(
                            text = option.arabicLabel.substringBefore(" ("),
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = option.fontFamily,
                            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Text("خلفية القراءة", style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ReadingSurfaceMode.entries.forEach { surface ->
                    val selected = prefs.readingSurface == surface
                    Surface(
                        color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onSurfaceSelect(surface) }
                    ) {
                        Text(
                            text = surface.arabicLabel,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                            maxLines = 1
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("وضع القراءة الخالي من المشتتات", style = MaterialTheme.typography.titleSmall)
                    Text("إخفاء العناصر الجانبية للتركيز التام", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = prefs.distractionFree, onCheckedChange = onDistractionFreeChange)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

fun copyTextWithFeedback(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "تم نسخ النص مع المصدر", Toast.LENGTH_SHORT).show()
}

fun shareTextWithSource(context: Context, title: String, bodyWithSource: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, title)
        putExtra(Intent.EXTRA_TEXT, "$bodyWithSource\n\n— تطبيق نور الهداية (الموسوعة الإسلامية)")
    }
    context.startActivity(Intent.createChooser(intent, "مشاركة عبر"))
}

@Composable
fun AyahNumberMedallion(number: Int, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .border(1.dp, GoldBright, CircleShape)
    ) {
        Text(
            text = number.toString(),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
