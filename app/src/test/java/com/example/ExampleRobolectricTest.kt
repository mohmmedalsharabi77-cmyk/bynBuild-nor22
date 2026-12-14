package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.HadithAndSunnahData
import com.example.data.content.LibraryJourneysAndCalendarData
import com.example.data.content.QiraatAndTafsirData
import com.example.data.content.QuranSurahsCatalog
import com.example.data.content.QuranVerifiedTexts
import com.example.data.content.SeerahAndProphetsData
import com.example.data.local.NoorDatabase
import com.example.data.local.ReadingPreferencesManager
import com.example.data.repository.NoorRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `verify app name and core encyclopedia integrity`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("نور الهداية", context.getString(R.string.app_name))

        // 114 Surahs summing to 6,236 Ayat and 30 Ajza
        assertEquals(114, QuranSurahsCatalog.allSurahs.size)
        assertEquals(6236, QuranSurahsCatalog.allSurahs.sumOf { it.ayahCount })
        assertEquals(30, QuranSurahsCatalog.allAjza.size)
        assertTrue(QuranVerifiedTexts.isFullSurahBundled(1))
        assertTrue(QuranVerifiedTexts.isFullSurahBundled(112))

        // 10 Qiraat Imams & 20 Rawis
        assertEquals(10, QiraatAndTafsirData.tenImams.size)
        assertEquals(20, QiraatAndTafsirData.tenImams.sumOf { it.rawis.size })

        // 13 Hadith Collections & 25 Prophets & 12 Book Categories
        assertEquals(13, HadithAndSunnahData.collections.size)
        assertEquals(25, SeerahAndProphetsData.prophets.size)
        assertEquals(12, LibraryJourneysAndCalendarData.books.size)
        assertEquals(7, LibraryJourneysAndCalendarData.knowledgeJourneys.size)
        assertEquals(12, LibraryJourneysAndCalendarData.hijriMonths.size)
    }

    @Test
    fun `verify arabic normalization and unified search`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = NoorDatabase.getInstance(context)
        val repo = NoorRepository(db.noorDao(), ReadingPreferencesManager(context))

        assertEquals("الحمد لله", NoorRepository.normalizeArabic("الْحَمْدُ لِلَّهِ"))

        val quranResults = repo.searchAllContent("الفاتحة")
        assertTrue(quranResults.isNotEmpty())

        val hadithResults = repo.searchAllContent("النيات")
        assertTrue(hadithResults.isNotEmpty())

        val prophetResults = repo.searchAllContent("يوسف")
        assertTrue(prophetResults.isNotEmpty())
    }

    @Test
    fun `verify main navigation tabs work in UI`() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("splash_overlay").performClick()
        composeTestRule.mainClock.advanceTimeBy(1600)
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_home").assertIsDisplayed()
        composeTestRule.onNodeWithTag("nav_quran").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("open_qiraat_card").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_library").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_search").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("global_search_input").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_profile").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("profile_list").performScrollToNode(hasTestTag("privacy_policy_button"))
        composeTestRule.onNodeWithTag("privacy_policy_button").assertIsDisplayed()
    }
}
