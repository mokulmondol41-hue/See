package com.example.model

import java.util.regex.Pattern

enum class ThumbnailQuality {
    MAXRES,
    HIGH,
    MEDIUM,
    DEFAULT
}

enum class PreviewMode {
    THUMBNAIL,
    INTERACTIVE_PLAYER
}

data class SampleVideo(
    val title: String,
    val description: String,
    val url: String,
    val videoId: String
)

object YouTubeHelper {
    // Regex patterns for YouTube URLs
    private val YOUTUBE_PATTERNS = listOf(
        // youtu.be/<id>
        Pattern.compile("""(?:https?://)?(?:www\.)?youtu\.be/([a-zA-Z0-9_-]{11})(?:\S*)?""", Pattern.CASE_INSENSITIVE),
        // youtube.com/watch?v=<id>
        Pattern.compile("""(?:https?://)?(?:www\.|m\.|music\.)?youtube\.com/watch\?(?:.*&)?v=([a-zA-Z0-9_-]{11})(?:&.*)?""", Pattern.CASE_INSENSITIVE),
        // youtube.com/shorts/<id>
        Pattern.compile("""(?:https?://)?(?:www\.|m\.)?youtube\.com/shorts/([a-zA-Z0-9_-]{11})(?:\S*)?""", Pattern.CASE_INSENSITIVE),
        // youtube.com/embed/<id>
        Pattern.compile("""(?:https?://)?(?:www\.|m\.)?youtube\.com/embed/([a-zA-Z0-9_-]{11})(?:\S*)?""", Pattern.CASE_INSENSITIVE),
        // youtube.com/live/<id>
        Pattern.compile("""(?:https?://)?(?:www\.|m\.)?youtube\.com/live/([a-zA-Z0-9_-]{11})(?:\S*)?""", Pattern.CASE_INSENSITIVE),
        // youtube.com/v/<id>
        Pattern.compile("""(?:https?://)?(?:www\.|m\.)?youtube\.com/v/([a-zA-Z0-9_-]{11})(?:\S*)?""", Pattern.CASE_INSENSITIVE),
        // Direct 11-char ID
        Pattern.compile("""^([a-zA-Z0-9_-]{11})$""")
    )

    fun extractVideoId(rawInput: String): String? {
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty()) return null

        for (pattern in YOUTUBE_PATTERNS) {
            val matcher = pattern.matcher(trimmed)
            if (matcher.find()) {
                val id = matcher.group(1)
                if (!id.isNullOrEmpty() && id.length == 11) {
                    return id
                }
            }
        }
        return null
    }

    fun getThumbnailUrl(videoId: String, quality: ThumbnailQuality = ThumbnailQuality.HIGH): String {
        return when (quality) {
            ThumbnailQuality.MAXRES -> "https://img.youtube.com/vi/$videoId/maxresdefault.jpg"
            ThumbnailQuality.HIGH -> "https://img.youtube.com/vi/$videoId/hqdefault.jpg"
            ThumbnailQuality.MEDIUM -> "https://img.youtube.com/vi/$videoId/mqdefault.jpg"
            ThumbnailQuality.DEFAULT -> "https://img.youtube.com/vi/$videoId/default.jpg"
        }
    }

    fun getEmbedHtml(videoId: String, autoplay: Boolean = true, mute: Boolean = true): String {
        val autoPlayParam = if (autoplay) "1" else "0"
        val muteParam = if (mute) "1" else "0"
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
                <style>
                    * { margin: 0; padding: 0; box-sizing: border-box; background: #000; overflow: hidden; }
                    body, html { width: 100%; height: 100%; display: flex; align-items: center; justify-content: center; background: #000; }
                    .video-container { position: relative; width: 100%; height: 100%; }
                    iframe { position: absolute; top: 0; left: 0; width: 100%; height: 100%; border: 0; }
                </style>
            </head>
            <body>
                <div class="video-container">
                    <iframe 
                        src="https://www.youtube-nocookie.com/embed/$videoId?autoplay=$autoPlayParam&mute=$muteParam&playsinline=1&controls=1&modestbranding=1&rel=0&loop=1&playlist=$videoId" 
                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                        allowfullscreen>
                    </iframe>
                </div>
            </body>
            </html>
        """.trimIndent()
    }

    val SAMPLE_VIDEOS = listOf(
        SampleVideo(
            title = "🌿 Nature 4K",
            description = "Wildlife & Landscapes",
            url = "https://www.youtube.com/watch?v=LXb3EKWsInQ",
            videoId = "LXb3EKWsInQ"
        ),
        SampleVideo(
            title = "🎵 Lofi Chill Beats",
            description = "Relaxing Music",
            url = "https://www.youtube.com/watch?v=jfKfPfyJRdk",
            videoId = "jfKfPfyJRdk"
        ),
        SampleVideo(
            title = "🌌 Space & Stars",
            description = "Cosmos 4K",
            url = "https://www.youtube.com/watch?v=udxRef3hJ4M",
            videoId = "udxRef3hJ4M"
        ),
        SampleVideo(
            title = "🏎️ Supercar Racing",
            description = "High Speed Action",
            url = "https://www.youtube.com/watch?v=aqz-KE-bpKQ",
            videoId = "aqz-KE-bpKQ"
        )
    )
}
