package com.translator.TalknLearn.screens.speech.photo

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import com.translator.TalknLearn.core.AppLogger
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import javax.inject.Inject

/** Opens a photo for translation. */
fun interface PhotoLoader {
    /** The photo upright and at most [MAX_EDGE_PX] on its long edge, or null if it cannot be read. */
    suspend fun load(uri: Uri): Bitmap?

    companion object {
        /** Large photos are made smaller first, to save memory (plan §3.2 step 1; tune on a phone). */
        const val MAX_EDGE_PX = 2560
    }
}

/**
 * Decodes with [BitmapFactory], reads the EXIF rotation, and shrinks very
 * large photos. OCR and drawing both use the bitmap this returns, so the text
 * boxes and the picture line up.
 */
class AndroidPhotoLoader @Inject constructor(
    @ApplicationContext private val context: Context,
) : PhotoLoader {

    override suspend fun load(uri: Uri): Bitmap? = withContext(Dispatchers.IO) {
        try {
            val resolver = context.contentResolver
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@withContext null
            val options = BitmapFactory.Options().apply {
                inSampleSize =
                    OverlayLayout.sampleSizeFor(bounds.outWidth, bounds.outHeight, PhotoLoader.MAX_EDGE_PX)
            }
            val decoded = resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) }
                ?: return@withContext null
            val orientation = resolver.openInputStream(uri)?.use {
                ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
            } ?: ExifInterface.ORIENTATION_NORMAL
            upright(decoded, OverlayLayout.rotationForExif(orientation))
        } catch (e: IOException) {
            unreadable(e)
        } catch (e: SecurityException) {
            unreadable(e)
        } catch (e: OutOfMemoryError) {
            unreadable(e)
        }
    }

    private fun unreadable(error: Throwable): Bitmap? {
        AppLogger.w(TAG, "Could not open the photo", error)
        return null
    }

    /** Turns and shrinks [bitmap] in one step, or returns it as it is when nothing changes. */
    private fun upright(bitmap: Bitmap, rotation: Int): Bitmap {
        val scale = OverlayLayout.scaleFor(bitmap.width, bitmap.height, PhotoLoader.MAX_EDGE_PX)
        if (rotation == 0 && scale == 1f) return bitmap
        val matrix = Matrix().apply {
            postScale(scale, scale)
            postRotate(rotation.toFloat())
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    private companion object {
        const val TAG = "PhotoLoader"
    }
}
