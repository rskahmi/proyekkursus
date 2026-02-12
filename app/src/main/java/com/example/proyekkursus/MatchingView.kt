package com.example.proyekkursus

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PointF
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat

class MatchingView(context: Context, attrs: AttributeSet) : View(context, attrs) {

    private val linePaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.colorPrimary)
        strokeWidth = 6f
        isAntiAlias = true
    }

    private val matchedLines = mutableListOf<Pair<PointF, PointF>>()

    fun addLine(start: PointF, end: PointF) {
        matchedLines.add(Pair(start, end))
        invalidate()
    }

    fun clearLines() {
        matchedLines.clear()
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        for ((start, end) in matchedLines) {
            canvas.drawLine(start.x, start.y, end.x, end.y, linePaint)
        }
    }
}
