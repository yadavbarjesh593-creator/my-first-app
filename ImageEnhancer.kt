package com.pixprompt.free.util

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint

/**
 * Free, fully on-device photo enhancement: brightness, contrast, saturation,
 * warmth and an optional sharpen pass. No server, no key, no watermark.
 */
object ImageEnhancer {

    fun enhance(
        source: Bitmap,
        brightness: Float,
        contrast: Float,
        saturation: Float,
        warmth: Float,
        sharpen: Boolean
    ): Bitmap {
        val output = Bitmap.createBitmap(source.width, source.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        paint.colorFilter = ColorMatrixColorFilter(
            colorMatrix(brightness, contrast, saturation, warmth)
        )
        canvas.drawBitmap(source, 0f, 0f, paint)
        return if (sharpen) sharpenBitmap(output) else output
    }

    private fun colorMatrix(
        brightness: Float,
        contrast: Float,
        saturation: Float,
        warmth: Float
    ): ColorMatrix {
        val c = contrast
        val offset = 128f * (1f - c) + brightness * 255f
        val warm = warmth * 40f

        val matrix = ColorMatrix(
            floatArrayOf(
                c, 0f, 0f, 0f, offset + warm,
                0f, c, 0f, 0f, offset,
                0f, 0f, c, 0f, offset - warm,
                0f, 0f, 0f, 1f, 0f
            )
        )
        matrix.postConcat(ColorMatrix().apply { setSaturation(saturation) })
        return matrix
    }

    /** Light unsharp mask with a 3x3 kernel: 0 -1 0 / -1 5 -1 / 0 -1 0. */
    private fun sharpenBitmap(source: Bitmap): Bitmap {
        val width = source.width
        val height = source.height
        val input = IntArray(width * height)
        source.getPixels(input, 0, width, 0, 0, width, height)
        val output = IntArray(width * height)

        for (y in 0 until height) {
            for (x in 0 until width) {
                val index = y * width + x
                if (x == 0 || y == 0 || x == width - 1 || y == height - 1) {
                    output[index] = input[index]
                    continue
                }
                val center = input[index]
                val up = input[index - width]
                val down = input[index + width]
                val left = input[index - 1]
                val right = input[index + 1]

                val r = clamp(channel(center, 16) * 5 - channel(up, 16) - channel(down, 16) - channel(left, 16) - channel(right, 16))
                val g = clamp(channel(center, 8) * 5 - channel(up, 8) - channel(down, 8) - channel(left, 8) - channel(right, 8))
                val b = clamp(channel(center, 0) * 5 - channel(up, 0) - channel(down, 0) - channel(left, 0) - channel(right, 0))
                val a = channel(center, 24)

                output[index] = (a shl 24) or (r shl 16) or (g shl 8) or b
            }
        }

        val result = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        result.setPixels(output, 0, width, 0, 0, width, height)
        return result
    }

    private fun channel(color: Int, shift: Int): Int = (color shr shift) and 0xFF

    private fun clamp(value: Int): Int = when {
        value < 0 -> 0
        value > 255 -> 255
        else -> value
    }
}
