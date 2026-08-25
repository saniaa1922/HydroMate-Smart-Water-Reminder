package com.sania.hydromate

import com.sania.hydromate.utils.DateTimeUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DateTimeUtilsTest {

    @Test
    fun testCalculateGoalFromWeight() {
        // 70kg * 35 = 2450ml -> rounded to nearest 50 = 2450ml
        val goal70 = DateTimeUtils.calculateGoalFromWeight(70f)
        assertEquals(2450, goal70)

        // 60kg * 35 = 2100ml
        val goal60 = DateTimeUtils.calculateGoalFromWeight(60f)
        assertEquals(2100, goal60)

        // 80kg * 35 = 2800ml
        val goal80 = DateTimeUtils.calculateGoalFromWeight(80f)
        assertEquals(2800, goal80)

        // Edge case: 0 or negative
        val goal0 = DateTimeUtils.calculateGoalFromWeight(0f)
        assertEquals(2000, goal0)
    }

    @Test
    fun testStartAndEndOfDay() {
        val now = System.currentTimeMillis()
        val start = DateTimeUtils.getStartOfDay(now)
        val end = DateTimeUtils.getEndOfDay(now)

        assertTrue(start < end)
        assertTrue(now in start..end)
    }
}
