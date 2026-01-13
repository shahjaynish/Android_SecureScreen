package com.ext.securescreen

import android.content.ContentResolver
import android.content.Context
import android.database.ContentObserver
import android.os.Handler
import android.provider.MediaStore
import com.ext.securescreen.callbacks.SecureScreenCallback

class ScreenshotDetector(
    context: Context,
    private val callback: SecureScreenCallback
) {

    private val resolver: ContentResolver = context.contentResolver

    private val observer = object : ContentObserver(Handler()) {
        override fun onChange(selfChange: Boolean) {
            super.onChange(selfChange)
            callback.onScreenshotDetected()
        }
    }

    fun start() {
        resolver.registerContentObserver(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            true,
            observer
        )
    }

    fun stop() {
        resolver.unregisterContentObserver(observer)
    }
}
