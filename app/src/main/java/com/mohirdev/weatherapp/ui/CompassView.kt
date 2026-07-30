package com.mohirdev.weatherapp.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

class CompassView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val circlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#4A3B7C")
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFFFFF")
        textSize = 28f
        textAlign = Paint.Align.CENTER
    }

    private val subTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#A392CC")
        textSize = 22f
        textAlign = Paint.Align.CENTER
    }

    private val needlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#00E5FF")
        style = Paint.Style.FILL
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w == 0f || h == 0f) return

        val cx = w / 2f
        val cy = h / 2f
        val radius = (w.coerceAtMost(h) / 2f) - 16f

        // Draw outer compass ring
        canvas.drawCircle(cx, cy, radius, circlePaint)

        // Draw cardinal directions
        canvas.drawText("N", cx, cy - radius + 28f, textPaint)
        canvas.drawText("S", cx, cy + radius - 10f, subTextPaint)
        canvas.drawText("W", cx - radius + 22f, cy + 8f, subTextPaint)
        canvas.drawText("E", cx + radius - 22f, cy + 8f, subTextPaint)

        // Draw center wind speed
        canvas.drawText("9.7", cx, cy + 4f, textPaint)
        canvas.drawText("km/h", cx, cy + 30f, subTextPaint)

        // Draw compass arrow at top-right (North-East direction)
        val angleRad = Math.toRadians(-60.0)
        val arrowX = cx + (radius - 8f) * cos(angleRad).toFloat()
        val arrowY = cy + (radius - 8f) * sin(angleRad).toFloat()
        canvas.drawCircle(arrowX, arrowY, 6f, needlePaint)
    }
}
