package com.mohirdev.weatherapp.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View

class AirQualityBarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val barPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val thumbGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#66FF4D8D")
        style = Paint.Style.FILL
    }
    private val thumbPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFFFFF")
        style = Paint.Style.FILL
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w == 0f || h == 0f) return

        val barHeight = 8f
        val topY = (h - barHeight) / 2f
        val rect = RectF(0f, topY, w, topY + barHeight)

        barPaint.shader = LinearGradient(
            0f, topY, w, topY,
            intArrayOf(
                Color.parseColor("#5D40C0"),
                Color.parseColor("#C845B2"),
                Color.parseColor("#FF4D8D")
            ),
            null,
            Shader.TileMode.CLAMP
        )

        canvas.drawRoundRect(rect, barHeight / 2f, barHeight / 2f, barPaint)

        // Draw glowing thumb at position ~30%
        val thumbX = w * 0.32f
        val thumbY = h / 2f
        canvas.drawCircle(thumbX, thumbY, 14f, thumbGlowPaint)
        canvas.drawCircle(thumbX, thumbY, 7f, thumbPaint)
    }
}
