package com.sania.hydromate.ui.customview

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.core.content.ContextCompat
import com.sania.hydromate.R

class CircularProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var currentProgress = 0f
    private var targetProgress = 0f
    private var currentMl = 0
    private var targetMl = 0
    private var goalMl = 2500

    private val strokeWidthPx = 28f

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = strokeWidthPx
        strokeCap = Paint.Cap.ROUND
        color = ContextCompat.getColor(context, R.color.secondary_container)
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = strokeWidthPx
        strokeCap = Paint.Cap.ROUND
        color = ContextCompat.getColor(context, R.color.primary)
    }

    private val mainTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        color = ContextCompat.getColor(context, R.color.primary)
        textSize = 64f
        isFakeBoldText = true
    }

    private val subTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        color = ContextCompat.getColor(context, R.color.on_surface_variant)
        textSize = 34f
    }

    private val oval = RectF()
    private var animator: ValueAnimator? = null

    fun setProgress(consumedMl: Int, totalGoalMl: Int, animate: Boolean = true) {
        this.goalMl = if (totalGoalMl > 0) totalGoalMl else 2500
        this.targetMl = consumedMl
        this.targetProgress = ((consumedMl.toFloat() / goalMl.toFloat()) * 100f).coerceAtMost(100f)

        if (animate) {
            animator?.cancel()
            val startProgress = currentProgress
            val startMl = currentMl

            animator = ValueAnimator.ofFloat(0f, 1f).apply {
                duration = 800
                interpolator = DecelerateInterpolator()
                addUpdateListener { va ->
                    val fraction = va.animatedFraction
                    currentProgress = startProgress + (targetProgress - startProgress) * fraction
                    currentMl = (startMl + (targetMl - startMl) * fraction).toInt()
                    invalidate()
                }
                start()
            }
        } else {
            currentProgress = targetProgress
            currentMl = targetMl
            invalidate()
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        val padding = strokeWidthPx + 16f
        oval.set(padding, padding, w - padding, h - padding)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Draw background full circle
        canvas.drawArc(oval, 0f, 360f, false, bgPaint)

        // Draw progress arc (-90 degrees is top)
        val sweepAngle = (currentProgress / 100f) * 360f
        if (sweepAngle > 0f) {
            canvas.drawArc(oval, -90f, sweepAngle, false, progressPaint)
        }

        // Draw center text
        val centerX = width / 2f
        val centerY = height / 2f

        val mainText = "${currentMl}ml"
        val subText = "/ ${goalMl}ml"

        // Center vertically
        canvas.drawText(mainText, centerX, centerY - 10f, mainTextPaint)
        canvas.drawText(subText, centerX, centerY + 45f, subTextPaint)
    }
}
