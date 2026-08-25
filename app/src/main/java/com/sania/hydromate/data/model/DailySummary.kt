package com.sania.hydromate.data.model

data class DailySummary(
    val dateString: String, // e.g. "2026-08-18"
    val dayLabel: String,   // e.g. "Mon", "Tue"
    val totalAmountMl: Int,
    val goalMl: Int,
    val isGoalReached: Boolean = totalAmountMl >= goalMl
)
