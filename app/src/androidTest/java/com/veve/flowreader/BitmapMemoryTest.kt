package com.veve.flowreader

import android.graphics.Bitmap
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.nio.ByteBuffer

@RunWith(AndroidJUnit4::class)
class BitmapMemoryTest {

    @Test
    fun testMemory() {
        val bitmapConfig = Bitmap.Config.ARGB_8888
        val width = 1000
        var height = 1000
        while (height < 25000) {
            Log.d(javaClass.name, "Building bitmap $width x $height")
            val bm = Bitmap.createBitmap(width, height, bitmapConfig)
            assertNotNull("OOM at ${width}x${height}", bm)
            System.gc()
            height += 1000
        }
    }

    @Test
    fun testConversion() {
        // Use createBitmap (same as production code in AbstractBookPage) so both bitmaps
        // have identical config/alphaType/colorSpace — sameAs checks all three.
        val width = 20
        val height = 31
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(x, y, android.graphics.Color.rgb(x * 10, y * 5, 128))
            }
        }
        val byteBuffer = ByteBuffer.allocate(bitmap.byteCount)
        bitmap.copyPixelsToBuffer(byteBuffer)
        byteBuffer.rewind()
        val convertedBitmap = Bitmap.createBitmap(bitmap.width, bitmap.height, bitmap.config!!)
        convertedBitmap.copyPixelsFromBuffer(byteBuffer)
        assertTrue(bitmap.sameAs(convertedBitmap))
    }

}
