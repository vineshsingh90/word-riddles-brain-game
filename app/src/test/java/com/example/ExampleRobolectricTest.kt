package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Word Riddles", appName)
  }

  @Test
  fun `application package name matches requested id`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    assertEquals("com.word.riddle.brain.game", BuildConfig.APPLICATION_ID)
    assertEquals("com.word.riddle.brain.game", context.packageName)
  }
}
