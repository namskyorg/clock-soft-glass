package com.namsky.softlightglass

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import android.graphics.Typeface
import android.text.format.DateFormat
import java.util.Calendar
import kotlin.math.roundToInt

/**
 * Renders pure numeric digits with Xiaomi HyperOS 4 Soft Light Glass optics:
 * 1) Outer soft light scattering halo (subtle luminance bloom)
 * 2) Subtle depth shadow for adaptive contrast on bright wallpapers
 * 3) Translucent frosted glass core fill (135-deg optical gradient)
 * 4) Specular top-left refraction rim highlight
 */
object SoftLightGlassRenderer {

    fun renderClockBitmap(
        context: Context,
        widthPx: Int,
        heightPx: Int,
        calendar: Calendar = Calendar.getInstance()
    ): Bitmap {
        val safeW = widthPx.coerceAtLeast(360)
        val safeH = heightPx.coerceAtLeast(160)
        val bitmap = Bitmap.createBitmap(safeW, safeH, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        val is24Hour = DateFormat.is24HourFormat(context)
        val pattern = if (is24Hour) "HH:mm" else "hh:mm"
        val timeText = DateFormat.format(pattern, calendar).toString()

        val textSize = (safeH * 0.68f).coerceAtMost(safeW * 0.30f)
        val typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)

        val basePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            this.textSize = textSize
            this.textAlign = Paint.Align.CENTER
            this.letterSpacing = -0.02f
            this.isSubpixelText = true
            this.isDither = true
        }

        val fm = basePaint.fontMetrics
        val cx = safeW / 2f
        val cy = safeH / 2f - (fm.ascent + fm.descent) / 2f

        // 1) Soft optical scattering halo (tán xạ mềm kiểu Soft Light Glass)
        val haloPaint = Paint(basePaint).apply {
            color = Color.argb(95, 255, 255, 255)
            maskFilter = BlurMaskFilter(textSize * 0.14f, BlurMaskFilter.Blur.NORMAL)
        }
        canvas.drawText(timeText, cx, cy, haloPaint)

        // 2) Subtle adaptive contrast shadow (giữ độ tương phản trên nền sáng)
        val shadowPaint = Paint(basePaint).apply {
            color = Color.argb(68, 18, 24, 38)
            maskFilter = BlurMaskFilter(textSize * 0.08f, BlurMaskFilter.Blur.NORMAL)
        }
        canvas.drawText(timeText, cx, cy + textSize * 0.032f, shadowPaint)

        // 3) Translucent Soft Glass core fill (135-degree optical gradient)
        val corePaint = Paint(basePaint).apply {
            style = Paint.Style.FILL
            shader = LinearGradient(
                cx - textSize, cy - textSize * 0.6f,
                cx + textSize, cy + textSize * 0.6f,
                intArrayOf(
                    Color.argb(242, 255, 255, 255),
                    Color.argb(196, 244, 248, 255),
                    Color.argb(220, 232, 240, 255)
                ),
                floatArrayOf(0f, 0.52f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawText(timeText, cx, cy, corePaint)

        // 4) Specular refraction rim (viền khúc xạ mảnh bắt sáng cạnh trên-trái)
        val rimPaint = Paint(basePaint).apply {
            style = Paint.Style.STROKE
            strokeWidth = (textSize * 0.014f).coerceAtLeast(1.4f)
            strokeJoin = Paint.Join.ROUND
            shader = LinearGradient(
                cx, cy - textSize * 0.55f,
                cx, cy + textSize * 0.55f,
                intArrayOf(
                    Color.argb(215, 255, 255, 255),
                    Color.argb(72, 255, 255, 255),
                    Color.argb(145, 224, 238, 255)
                ),
                floatArrayOf(0f, 0.55f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawText(timeText, cx, cy, rimPaint)

        return bitmap
    }

    fun dpToPx(context: Context, dp: Int): Int {
        return (dp * context.resources.displayMetrics.density).roundToInt()
    }
}
