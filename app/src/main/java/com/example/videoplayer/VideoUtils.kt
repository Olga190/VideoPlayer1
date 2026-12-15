package com.example.videoplayer

import android.content.Context
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.net.Uri
import java.io.File

object VideoUtils {

    @JvmStatic
    fun getVideoDuration(context: Context, videoPath: String): Long {
        val retriever = MediaMetadataRetriever()
        try {
            if (videoPath.startsWith("http")) {
                retriever.setDataSource(videoPath, HashMap())
            } else {
                val videoFile = File(videoPath)
                if (videoFile.exists()) {
                    retriever.setDataSource(videoFile.absolutePath)
                } else {
                    retriever.setDataSource(context, Uri.fromFile(File(videoPath)))
                }
            }

            val durationStr = retriever.extractMetadata(
                MediaMetadataRetriever.METADATA_KEY_DURATION
            )
            if (durationStr != null) {
                return durationStr.toLong()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            try {
                retriever.release()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return 0
    }
}