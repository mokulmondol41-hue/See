package com.example

import com.example.model.YouTubeHelper
import com.example.viewmodel.MultiPreviewViewModel
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun testExtractVideoId_variousFormats() {
    // Watch URL
    assertEquals("dQw4w9WgXcQ", YouTubeHelper.extractVideoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ"))
    assertEquals("dQw4w9WgXcQ", YouTubeHelper.extractVideoId("http://youtube.com/watch?v=dQw4w9WgXcQ&feature=share"))
    
    // Short URL
    assertEquals("dQw4w9WgXcQ", YouTubeHelper.extractVideoId("https://youtu.be/dQw4w9WgXcQ"))
    
    // Shorts
    assertEquals("LXb3EKWsInQ", YouTubeHelper.extractVideoId("https://www.youtube.com/shorts/LXb3EKWsInQ"))
    
    // Embed
    assertEquals("aqz-KE-bpKQ", YouTubeHelper.extractVideoId("https://www.youtube.com/embed/aqz-KE-bpKQ"))
    
    // Direct 11 char ID
    assertEquals("dQw4w9WgXcQ", YouTubeHelper.extractVideoId("dQw4w9WgXcQ"))
    
    // Invalid
    assertNull(YouTubeHelper.extractVideoId(""))
    assertNull(YouTubeHelper.extractVideoId("   "))
    assertNull(YouTubeHelper.extractVideoId("https://google.com/test"))
    assertNull(YouTubeHelper.extractVideoId("12345"))
  }

  @Test
  fun testThumbnailUrl() {
    val url = YouTubeHelper.getThumbnailUrl("dQw4w9WgXcQ")
    assertTrue(url.contains("dQw4w9WgXcQ"))
    assertTrue(url.startsWith("https://img.youtube.com/vi/"))
  }

  @Test
  fun testViewModelGenerateAndClear() {
    val vm = MultiPreviewViewModel()
    
    // Test validation on empty
    vm.generateGrid()
    assertNotNull(vm.uiState.value.errorMessage)
    assertFalse(vm.uiState.value.isGridGenerated)

    // Test valid video
    vm.onUrlChange("https://youtu.be/dQw4w9WgXcQ")
    vm.onSelectPresetCount(6)
    vm.generateGrid()

    assertNull(vm.uiState.value.errorMessage)
    assertTrue(vm.uiState.value.isGridGenerated)
    assertEquals("dQw4w9WgXcQ", vm.uiState.value.generatedVideoId)
    assertEquals(6, vm.uiState.value.generatedBoxCount)

    // Test clear
    vm.clearAll()
    assertFalse(vm.uiState.value.isGridGenerated)
    assertNull(vm.uiState.value.generatedVideoId)
    assertEquals(0, vm.uiState.value.generatedBoxCount)
  }
}

