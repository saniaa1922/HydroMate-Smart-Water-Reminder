package com.sania.hydromate

import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.data.model.DailySummary
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ModelLogicTest {

    @Test
    fun beverageType_fromString_matchesKnownValues() {
        assertEquals(BeverageType.WATER, BeverageType.fromString("WATER"))
        assertEquals(BeverageType.COFFEE, BeverageType.fromString("coffee"))
        assertEquals(BeverageType.TEA, BeverageType.fromString("Tea"))
        assertEquals(BeverageType.JUICE, BeverageType.fromString("JUICE"))
        assertEquals(BeverageType.SODA, BeverageType.fromString("soda"))
    }

    @Test
    fun beverageType_fromString_fallsBackToWaterForUnknownOrNull() {
        assertEquals(BeverageType.WATER, BeverageType.fromString(null))
        assertEquals(BeverageType.WATER, BeverageType.fromString(""))
        assertEquals(BeverageType.WATER, BeverageType.fromString("not_a_real_beverage"))
    }

    @Test
    fun dailySummary_isGoalReached_trueWhenAtOrAboveGoal() {
        val exact = DailySummary(dateString = "2026-01-01", dayLabel = "Thu", totalAmountMl = 2000, goalMl = 2000)
        val above = DailySummary(dateString = "2026-01-01", dayLabel = "Thu", totalAmountMl = 2500, goalMl = 2000)
        assertTrue(exact.isGoalReached)
        assertTrue(above.isGoalReached)
    }

    @Test
    fun dailySummary_isGoalReached_falseWhenBelowGoal() {
        val below = DailySummary(dateString = "2026-01-01", dayLabel = "Thu", totalAmountMl = 500, goalMl = 2000)
        assertFalse(below.isGoalReached)
    }
}
