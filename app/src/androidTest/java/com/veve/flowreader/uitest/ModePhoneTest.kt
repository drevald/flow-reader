package com.veve.flowreader.uitest

import android.content.Intent
import android.view.View
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.ActivityTestRule
import com.veve.flowreader.Constants
import com.veve.flowreader.R
import com.veve.flowreader.views.PageActivity
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class ModePhoneTest : BookTest() {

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
        bookRecord.mode = Constants.VIEW_MODE_PHONE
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
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_PHONE)
        val showButton = pageActivity.findViewById<View>(R.id.show)
        InstrumentationRegistry.getInstrumentation().runOnMainSync { showButton.callOnClick() }
        assertTrue(pageActivity.viewMode == Constants.VIEW_MODE_ORIGINAL)
    }
}
