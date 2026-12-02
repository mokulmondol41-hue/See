package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.model.PreviewMode
import com.example.model.SampleVideo
import com.example.model.YouTubeHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MultiPreviewUiState(
    val urlInput: String = "",
    val boxCount: Int = 4,
    val customCountInput: String = "4",
    val generatedVideoId: String? = null,
    val generatedBoxCount: Int = 0,
    val isGridGenerated: Boolean = false,
    val errorMessage: String? = null,
    val previewMode: PreviewMode = PreviewMode.THUMBNAIL,
    val isMutedAll: Boolean = true,
    val fullscreenVideoId: String? = null,
    val fullscreenBoxIndex: Int? = null
)

class MultiPreviewViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MultiPreviewUiState())
    val uiState: StateFlow<MultiPreviewUiState> = _uiState.asStateFlow()

    val presetCounts = listOf(1, 2, 4, 6, 8, 9, 12, 16)

    fun onUrlChange(newUrl: String) {
        _uiState.update {
            it.copy(
                urlInput = newUrl,
                errorMessage = null
            )
        }
    }

    fun onSelectPresetCount(count: Int) {
        val safeCount = count.coerceIn(1, 36)
        _uiState.update {
            it.copy(
                boxCount = safeCount,
                customCountInput = safeCount.toString()
            )
        }
    }

    fun onCustomCountChange(input: String) {
        val filtered = input.filter { it.isDigit() }
        val parsed = filtered.toIntOrNull()
        _uiState.update {
            it.copy(
                customCountInput = filtered,
                boxCount = parsed?.coerceIn(1, 36) ?: it.boxCount
            )
        }
    }

    fun onSelectSample(sample: SampleVideo) {
        _uiState.update {
            it.copy(
                urlInput = sample.url,
                errorMessage = null
            )
        }
    }

    fun generateGrid() {
        val currentUrl = _uiState.value.urlInput.trim()
        if (currentUrl.isEmpty()) {
            _uiState.update {
                it.copy(
                    errorMessage = "দয়া করে একটি YouTube ভিডিওর লিংক দিন। (Please enter a YouTube video link)"
                )
            }
            return
        }

        val videoId = YouTubeHelper.extractVideoId(currentUrl)
        if (videoId == null) {
            _uiState.update {
                it.copy(
                    errorMessage = "অসমর্থিত বা ভুল YouTube লিংক! সঠিক লিংক দিন। (Invalid YouTube link format)"
                )
            }
            return
        }

        val targetCount = _uiState.value.boxCount.coerceIn(1, 36)

        _uiState.update {
            it.copy(
                generatedVideoId = videoId,
                generatedBoxCount = targetCount,
                isGridGenerated = true,
                errorMessage = null
            )
        }
    }

    fun clearAll() {
        _uiState.update {
            it.copy(
                urlInput = "",
                generatedVideoId = null,
                generatedBoxCount = 0,
                isGridGenerated = false,
                errorMessage = null,
                fullscreenVideoId = null
            )
        }
    }

    fun togglePreviewMode() {
        _uiState.update {
            val newMode = if (it.previewMode == PreviewMode.THUMBNAIL) {
                PreviewMode.INTERACTIVE_PLAYER
            } else {
                PreviewMode.THUMBNAIL
            }
            it.copy(previewMode = newMode)
        }
    }

    fun toggleMuteAll() {
        _uiState.update {
            it.copy(isMutedAll = !it.isMutedAll)
        }
    }

    fun openFullscreen(videoId: String, boxIndex: Int) {
        _uiState.update {
            it.copy(
                fullscreenVideoId = videoId,
                fullscreenBoxIndex = boxIndex
            )
        }
    }

    fun closeFullscreen() {
        _uiState.update {
            it.copy(
                fullscreenVideoId = null,
                fullscreenBoxIndex = null
            )
        }
    }
}
