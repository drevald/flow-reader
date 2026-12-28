package com.veve.flowreader.uitest

import android.content.Intent
import android.view.View
import android.view.View.INVISIBLE
import android.view.View.VISIBLE
import android.widget.LinearLayout
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.ActivityTestRule
import com.veve.flowreader.Constants
import com.veve.flowreader.R
import com.veve.flowreader.views.PageActivity
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class ModeBookTest : BookTest() {

    lateinit var pageActivity: PageActivity

    @Rule
    @JvmField
    val pageActivityRule = ActivityTestRule(
        PageActivity::class.java,
        true,   // initialTouchMode
        false   // launchActivity
    )

    @Before
    fun getActivity() {
        bookRecord.mode = Constants.VIEW_MODE_ORIGINAL
        booksCollection.updateBook(bookRecord)
        val intent = Intent("com.veve.flowreader.views.PageActivity").apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            putExtra(Constants.BOOK_ID, testBookId)
            putExtra(Constants.POSITION, 1)
        }
        pageActivity = pageActivityRule.launchActivity(intent)
    }

    @Test
    fun testShowButton() {
        val showButton = pageActivity.findViewById<View>(R.id.show)
        assertTrue(showButton.visibility == VISIBLE)
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_ORIGINAL)
        assertTrue(pageActivity.findViewById<View>(R.id.bottomBar).visibility == INVISIBLE)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { showButton.callOnClick() }
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_PHONE)
    }

    @Test
    fun testSwitchShowButton() {
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_ORIGINAL)

        val page = pageActivity.findViewById<LinearLayout>(R.id.page)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { page.callOnClick() }
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()

        val showButton = pageActivity.findViewById<View>(R.id.show)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { showButton.callOnClick() }
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_PHONE)
        assertTrue(pageActivity.book.mode == Constants.VIEW_MODE_PHONE)
    }

    @Test
    fun testZoom() {
        assertEquals(pageActivity.book.zoomOriginal, 1.0f)
        val zoomInButton = pageActivity.findViewById<View>(R.id.larger_text)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { zoomInButton.callOnClick() }
        assertEquals(pageActivity.book.zoomOriginal, 1.25f)
        val zoomOutButton = pageActivity.findViewById<View>(R.id.smaller_text)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { zoomOutButton.callOnClick() }
        assertEquals(pageActivity.book.zoomOriginal, 1.0f)

        for (i in 0 until 16) {
            InstrumentationRegistry.getInstrumentation().runOnMainSync { zoomOutButton.callOnClick() }
            Thread.sleep(1000)
        }

        for (i in 0 until 16) {
            InstrumentationRegistry.getInstrumentation().runOnMainSync { zoomInButton.callOnClick() }
            Thread.sleep(1000)
        }
    }
}
