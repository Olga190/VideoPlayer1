package com.example.videoplayer

import android.graphics.Bitmap

class VideoItem(
    val title: String,
    val videoPath: String,
    var duration: Long
) {
    var thumbnail: Bitmap? = null

    val formattedDuration: String
        get() {
            if (duration <= 0) return "--:--"
            val minutes = duration / 60000
            val seconds = (duration % 60000) / 1000
            return String.format("%02d:%02d", minutes, seconds)
        }
}