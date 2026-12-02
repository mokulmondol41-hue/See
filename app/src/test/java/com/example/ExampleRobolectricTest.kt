package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.YouTubeHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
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
    assertEquals("YouTube Multi Preview", appName)
  }

  @Test
  fun `validate YouTubeHelper extractVideoId in android context`() {
    val id1 = YouTubeHelper.extractVideoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ")
    assertEquals("dQw4w9WgXcQ", id1)

    val id2 = YouTubeHelper.extractVideoId("https://youtu.be/dQw4w9WgXcQ?t=10")
    assertEquals("dQw4w9WgXcQ", id2)

    val id3 = YouTubeHelper.extractVideoId("https://www.youtube.com/shorts/LXb3EKWsInQ")
    assertEquals("LXb3EKWsInQ", id3)

    val invalid = YouTubeHelper.extractVideoId("https://google.com")
    assertNull(invalid)
  }
}

