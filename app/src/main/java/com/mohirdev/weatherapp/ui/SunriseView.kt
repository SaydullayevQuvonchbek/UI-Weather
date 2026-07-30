package com.mohirdev.weatherapp.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View
import kotlin.math.sin

class SunriseView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#90CAF9")
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    private val horizonPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#4A3B7C")
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val dashedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#3B2D6B")
        style = Paint.Style.STROKE
        strokeWidth = 4f
        pathEffect = DashPathEffect(floatArrayOf(12f, 12f), 0f)
    }

    private val sunGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#66FFD700")
        style = Paint.Style.FILL
    }

    private val sunCorePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFFFFF")
        style = Paint.Style.FILL
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w == 0f || h == 0f) return

        val horizonY = h * 0.7f
        val arcTopY = h * 0.15f

        // Draw horizon line
        canvas.drawLine(0f, horizonY, w, horizonY, horizonPaint)

        // Draw sine arc (above horizon)
        val arcPath = Path()
        arcPath.moveTo(w * 0.1f, horizonY)
        arcPath.quadTo(w * 0.5f, arcTopY - 20f, w * 0.9f, horizonY)
        canvas.drawPath(arcPath, arcPaint)

        // Draw dashed arc (below horizon)
        val dashPath = Path()
        dashPath.moveTo(w * 0.1f, horizonY)
        dashPath.quadTo(w * 0.5f, h + 20f, w * 0.9f, horizonY)
        canvas.drawPath(dashPath, dashedPaint)

        // Draw Sun dot on the arc (around 30% progress on the curve)
        val progress = 0.35f
        val sunX = w * 0.1f + (w * 0.8f) * progress
        val sunY = horizonY - (horizonY - arcTopY) * sin(progress * Math.PI).toFloat()

        canvas.drawCircle(sunX, sunY, 16f, sunGlowPaint)
        canvas.drawCircle(sunX, sunY, 8f, sunCorePaint)
    }
}
