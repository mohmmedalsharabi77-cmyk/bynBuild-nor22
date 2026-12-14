package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.ContentType
import com.example.ui.navigation.NoorRoutes
import com.example.ui.screens.AdhkarScreen
import com.example.ui.screens.BookReaderScreen
import com.example.ui.screens.BooksLibraryScreen
import com.example.ui.screens.CompanionsScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.HadithDetailScreen
import com.example.ui.screens.HadithLibraryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IslamicCalendarScreen
import com.example.ui.screens.IslamicHistoryScreen
import com.example.ui.screens.JourneysScreen
import com.example.ui.screens.LibraryHubScreen
import com.example.ui.screens.NoorSplashOverlay
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.screens.ProphetsScreen
import com.example.ui.screens.QiraatScreen
import com.example.ui.screens.QuranHubScreen
import com.example.ui.screens.SeerahScreen
import com.example.ui.screens.SunnahScreen
import com.example.ui.screens.SurahReaderScreen
import com.example.ui.screens.TafsirAndSciencesScreen
import com.example.ui.theme.NoorAlhidayahTheme
import com.example.ui.viewmodel.NoorViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: NoorViewModel = viewModel()
            val prefs by viewModel.preferences.collectAsStateWithLifecycle()

            NoorAlhidayahTheme(themeMode = prefs.appThemeMode, forceRtl = true) {
                NoorAlhidayahAppShell(viewModel = viewModel)
            }
        }
    }
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

@Composable
fun NoorAlhidayahAppShell(viewModel: NoorViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val history by viewModel.readingHistory.collectAsStateWithLifecycle()
    val bookProgress by viewModel.bookProgressList.collectAsStateWithLifecycle()
    val completedJourneys by viewModel.completedJourneySteps.collectAsStateWithLifecycle()
    val offlinePacks by viewModel.offlinePacks.collectAsStateWithLifecycle()
    val errorReports by viewModel.errorReports.collectAsStateWithLifecycle()
    val spotlight by viewModel.dailySpotlight.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val dhikrCounts by viewModel.dhikrCounts.collectAsStateWithLifecycle()

    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1400)
        showSplash = false
    }

    val bottomTabs = listOf(
        BottomNavTab(NoorRoutes.HOME, "الرئيسية", Icons.Filled.Home, "nav_home"),
        BottomNavTab(NoorRoutes.QURAN, "القرآن", Icons.AutoMirrored.Filled.MenuBook, "nav_quran"),
        BottomNavTab(NoorRoutes.LIBRARY, "المكتبة", Icons.AutoMirrored.Filled.LibraryBooks, "nav_library"),
        BottomNavTab(NoorRoutes.SEARCH, "البحث", Icons.Filled.Search, "nav_search"),
        BottomNavTab(NoorRoutes.PROFILE, "حسابي", Icons.Filled.Person, "nav_profile")
    )

    val navigateTo: (String) -> Unit = { route ->
        if (route in NoorRoutes.bottomNavRoutes) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        } else {
            navController.navigate(route)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (currentRoute in NoorRoutes.bottomNavRoutes) {
                    NavigationBar(windowInsets = WindowInsets.navigationBars) {
                        bottomTabs.forEach { tab ->
                            NavigationBarItem(
                                selected = currentRoute == tab.route,
                                onClick = { navigateTo(tab.route) },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = NoorRoutes.HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(NoorRoutes.HOME) {
                    HomeScreen(
                        spotlight = spotlight,
                        prefs = prefs,
                        favorites = favorites,
                        notes = notes,
                        bookProgress = bookProgress,
                        completedJourneySteps = completedJourneys,
                        onNavigate = navigateTo
                    )
                }

                composable(NoorRoutes.QURAN) {
                    QuranHubScreen(
                        bookmarks = bookmarks,
                        prefs = prefs,
                        onNavigate = navigateTo
                    )
                }

                composable(NoorRoutes.LIBRARY) {
                    LibraryHubScreen(onNavigate = navigateTo)
                }

                composable(NoorRoutes.SEARCH) {
                    GlobalSearchScreen(
                        query = searchQuery,
                        results = searchResults,
                        onQueryChange = viewModel::updateSearchQuery,
                        onNavigate = navigateTo
                    )
                }

                composable(NoorRoutes.PROFILE) {
                    ProfileSettingsScreen(
                        prefs = prefs,
                        favorites = favorites,
                        bookmarks = bookmarks,
                        notes = notes,
                        history = history,
                        offlinePacks = offlinePacks,
                        errorReports = errorReports,
                        onNavigate = navigateTo,
                        onSetThemeMode = viewModel::setAppThemeMode,
                        onSetFontSize = viewModel::setFontSize,
                        onSetFontOption = viewModel::setFontOption,
                        onSetReadingSurface = viewModel::setReadingSurface,
                        onSetLineSpacing = viewModel::setLineSpacing,
                        onDeleteNote = viewModel::deleteNote,
                        onToggleOfflinePack = viewModel::toggleOfflinePack,
                        onSubmitErrorReport = viewModel::submitErrorReport,
                        onClearAllLocalData = viewModel::clearAllLocalData
                    )
                }

                composable(
                    route = NoorRoutes.SURAH_READER,
                    arguments = listOf(navArgument("surahNumber") { type = NavType.IntType })
                ) { entry ->
                    val surahNumber = entry.arguments?.getInt("surahNumber") ?: 1
                    SurahReaderScreen(
                        surahNumber = surahNumber,
                        prefs = prefs,
                        favorites = favorites,
                        bookmarks = bookmarks,
                        notes = notes,
                        onBack = { navController.popBackStack() },
                        onNavigateQiraat = { navigateTo(NoorRoutes.QIRAAT) },
                        onToggleFavorite = { ayah, surahName ->
                            viewModel.toggleFavorite(
                                key = "AYAH:${ayah.surahNumber}:${ayah.ayahNumber}",
                                contentType = ContentType.AYAH,
                                itemId = "ayah_${ayah.surahNumber}_${ayah.ayahNumber}",
                                title = "سورة $surahName — آية ${ayah.ayahNumber}",
                                subtitle = ayah.textUthmani,
                                source = "القرآن الكريم",
                                route = NoorRoutes.surahReader(ayah.surahNumber)
                            )
                        },
                        onToggleBookmark = { ayah, surahName ->
                            viewModel.toggleBookmark(
                                key = "AYAH:${ayah.surahNumber}:${ayah.ayahNumber}",
                                contentType = ContentType.AYAH,
                                itemId = "ayah_${ayah.surahNumber}_${ayah.ayahNumber}",
                                title = "سورة $surahName — آية ${ayah.ayahNumber}",
                                locationLabel = "الجزء ${ayah.juzNumber} • صفحة ${ayah.pageNumber}",
                                route = NoorRoutes.surahReader(ayah.surahNumber)
                            )
                        },
                        onAddNote = { itemId, title, text ->
                            viewModel.addNote(ContentType.AYAH, itemId, title, text)
                        },
                        onRecordVisit = { title, subtitle ->
                            viewModel.recordVisit(
                                key = "SURAH:$surahNumber",
                                contentType = ContentType.AYAH,
                                itemId = "surah_$surahNumber",
                                title = title,
                                progressLabel = subtitle,
                                route = NoorRoutes.surahReader(surahNumber)
                            )
                        },
                        onUpdateFontSize = viewModel::setFontSize,
                        onUpdateLineSpacing = viewModel::setLineSpacing,
                        onSelectFont = viewModel::setFontOption,
                        onSelectSurface = viewModel::setReadingSurface,
                        onToggleDistractionFree = viewModel::setDistractionFree
                    )
                }

                composable(NoorRoutes.QIRAAT) {
                    QiraatScreen(
                        prefs = prefs,
                        onSelectQiraat = viewModel::setSelectedQiraat,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(NoorRoutes.TAFSIR) {
                    TafsirAndSciencesScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.HADITH) {
                    HadithLibraryScreen(
                        onOpenHadith = { id -> navigateTo(NoorRoutes.hadithDetail(id)) },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = NoorRoutes.HADITH_DETAIL,
                    arguments = listOf(navArgument("hadithId") { type = NavType.StringType })
                ) { entry ->
                    val hadithId = entry.arguments?.getString("hadithId") ?: "h_bukhari_1"
                    HadithDetailScreen(
                        hadithId = hadithId,
                        prefs = prefs,
                        favorites = favorites,
                        notes = notes,
                        onBack = { navController.popBackStack() },
                        onToggleFavorite = { h ->
                            viewModel.toggleFavorite(
                                key = "HADITH:${h.id}",
                                contentType = ContentType.HADITH,
                                itemId = h.id,
                                title = "${h.collectionTitle} (${h.hadithNumber})",
                                subtitle = h.textArabic,
                                source = "${h.narrator} • ${h.grade.arabicLabel}",
                                route = NoorRoutes.hadithDetail(h.id)
                            )
                        },
                        onAddNote = { itemId, title, text ->
                            viewModel.addNote(ContentType.HADITH, itemId, title, text)
                        },
                        onRecordVisit = { title, subtitle ->
                            viewModel.recordVisit(
                                key = "HADITH:$hadithId",
                                contentType = ContentType.HADITH,
                                itemId = hadithId,
                                title = title,
                                progressLabel = subtitle,
                                route = NoorRoutes.hadithDetail(hadithId)
                            )
                        }
                    )
                }

                composable(NoorRoutes.SUNNAH) {
                    SunnahScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.SEERAH) {
                    SeerahScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.PROPHETS) {
                    ProphetsScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.COMPANIONS) {
                    CompanionsScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.BOOKS) {
                    BooksLibraryScreen(
                        bookProgressList = bookProgress,
                        onOpenBook = { bookId -> navigateTo(NoorRoutes.bookReader(bookId)) },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = NoorRoutes.BOOK_READER,
                    arguments = listOf(navArgument("bookId") { type = NavType.StringType })
                ) { entry ->
                    val bookId = entry.arguments?.getString("bookId") ?: "bk_nawawi40"
                    BookReaderScreen(
                        bookId = bookId,
                        prefs = prefs,
                        bookProgressList = bookProgress,
                        favorites = favorites,
                        onBack = { navController.popBackStack() },
                        onSaveBookProgress = viewModel::saveBookProgress,
                        onToggleFavorite = { book ->
                            viewModel.toggleFavorite(
                                key = "BOOK:${book.id}",
                                contentType = ContentType.BOOK,
                                itemId = book.id,
                                title = book.title,
                                subtitle = book.briefDescription,
                                source = book.author,
                                route = NoorRoutes.bookReader(book.id)
                            )
                        },
                        onRecordVisit = { title, subtitle ->
                            viewModel.recordVisit(
                                key = "BOOK:$bookId",
                                contentType = ContentType.BOOK,
                                itemId = bookId,
                                title = title,
                                progressLabel = subtitle,
                                route = NoorRoutes.bookReader(bookId)
                            )
                        },
                        onUpdateFontSize = viewModel::setFontSize,
                        onUpdateLineSpacing = viewModel::setLineSpacing,
                        onSelectFont = viewModel::setFontOption,
                        onSelectSurface = viewModel::setReadingSurface,
                        onToggleDistractionFree = viewModel::setDistractionFree
                    )
                }

                composable(NoorRoutes.ADHKAR) {
                    AdhkarScreen(
                        dhikrCounts = dhikrCounts,
                        favorites = favorites,
                        onIncrementCount = viewModel::incrementDhikrCount,
                        onResetCount = viewModel::resetDhikrCount,
                        onToggleFavorite = { dhikr ->
                            viewModel.toggleFavorite(
                                key = "DHIKR:${dhikr.id}",
                                contentType = ContentType.DHIKR,
                                itemId = dhikr.id,
                                title = dhikr.category.title,
                                subtitle = dhikr.text,
                                source = dhikr.source,
                                route = NoorRoutes.ADHKAR
                            )
                        },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(NoorRoutes.HISTORY) {
                    IslamicHistoryScreen(onBack = { navController.popBackStack() })
                }

                composable(NoorRoutes.JOURNEYS) {
                    JourneysScreen(
                        completedSteps = completedJourneys,
                        onToggleStep = viewModel::toggleJourneyStep,
                        onNavigate = navigateTo,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(NoorRoutes.CALENDAR) {
                    IslamicCalendarScreen(onBack = { navController.popBackStack() })
                }
            }
        }

        AnimatedVisibility(
            visible = showSplash,
            exit = fadeOut()
        ) {
            NoorSplashOverlay(onDismiss = { showSplash = false })
        }
    }
}
