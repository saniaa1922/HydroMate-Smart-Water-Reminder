package com.sania.hydromate.data.repository

import androidx.lifecycle.LiveData
import com.sania.hydromate.data.database.AchievementDao
import com.sania.hydromate.data.database.UserDao
import com.sania.hydromate.data.database.WaterIntakeDao
import com.sania.hydromate.data.model.Achievement
import com.sania.hydromate.data.model.DailySummary
import com.sania.hydromate.data.model.User
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.utils.DateTimeUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar

class HydroMateRepository(
    private val userDao: UserDao,
    private val waterIntakeDao: WaterIntakeDao,
    private val achievementDao: AchievementDao,
    private val preferencesRepository: PreferencesRepository
) {

    val user: LiveData<User?> = userDao.getUser()
    val allIntakes: LiveData<List<WaterIntake>> = waterIntakeDao.getAllIntakes()
    val allAchievements: LiveData<List<Achievement>> = achievementDao.getAllAchievements()

    fun getTodayIntakes(): LiveData<List<WaterIntake>> {
        val start = DateTimeUtils.getStartOfDay()
        val end = DateTimeUtils.getEndOfDay()
        return waterIntakeDao.getIntakesBetween(start, end)
    }

    fun getTodayTotalIntake(): LiveData<Int?> {
        val start = DateTimeUtils.getStartOfDay()
        val end = DateTimeUtils.getEndOfDay()
        return waterIntakeDao.getTotalIntakeBetween(start, end)
    }

    suspend fun logIntake(intake: WaterIntake): Long = withContext(Dispatchers.IO) {
        val id = waterIntakeDao.insertIntake(intake)
        checkAndUnlockAchievements(intake)
        id
    }

    suspend fun deleteIntake(intake: WaterIntake) = withContext(Dispatchers.IO) {
        waterIntakeDao.deleteIntake(intake)
    }

    suspend fun saveUser(user: User) = withContext(Dispatchers.IO) {
        userDao.insertUser(user)
        preferencesRepository.userName = user.name
        preferencesRepository.userWeight = user.weightKg
        preferencesRepository.dailyGoalMl = user.dailyGoalMl
        preferencesRepository.wakeupTime = user.wakeupTime
        preferencesRepository.sleepTime = user.sleepTime
        preferencesRepository.notificationsEnabled = user.notificationsEnabled
        preferencesRepository.reminderIntervalMinutes = user.reminderIntervalMinutes
        preferencesRepository.isDarkMode = user.darkModeEnabled
    }

    suspend fun getWeeklyStatistics(goalMl: Int): List<DailySummary> = withContext(Dispatchers.IO) {
        val list = mutableListOf<DailySummary>()

        // Generate past 7 days (from 6 days ago up to today)
        for (i in 6 downTo 0) {
            val dayCal = Calendar.getInstance()
            dayCal.add(Calendar.DAY_OF_YEAR, -i)
            val dayStart = DateTimeUtils.getStartOfDay(dayCal.timeInMillis)
            val dayEnd = DateTimeUtils.getEndOfDay(dayCal.timeInMillis)

            val total = waterIntakeDao.getTotalIntakeBetweenDirect(dayStart, dayEnd) ?: 0
            val dateStr = DateTimeUtils.formatDate(dayStart)
            val dayLabel = DateTimeUtils.getDayLabel(dayStart)

            list.add(
                DailySummary(
                    dateString = dateStr,
                    dayLabel = dayLabel,
                    totalAmountMl = total,
                    goalMl = goalMl
                )
            )
        }
        list
    }

    suspend fun calculateCurrentStreak(goalMl: Int): Int = withContext(Dispatchers.IO) {
        var streak = 0
        var checkCal = Calendar.getInstance()

        // Check if today goal reached, if not check from yesterday
        val todayStart = DateTimeUtils.getStartOfDay(checkCal.timeInMillis)
        val todayEnd = DateTimeUtils.getEndOfDay(checkCal.timeInMillis)
        val todayTotal = waterIntakeDao.getTotalIntakeBetweenDirect(todayStart, todayEnd) ?: 0

        if (todayTotal >= goalMl) {
            streak++
        }

        // Loop backwards
        for (i in 1..60) {
            val prevCal = Calendar.getInstance()
            prevCal.add(Calendar.DAY_OF_YEAR, -i)
            val prevStart = DateTimeUtils.getStartOfDay(prevCal.timeInMillis)
            val prevEnd = DateTimeUtils.getEndOfDay(prevCal.timeInMillis)

            val prevTotal = waterIntakeDao.getTotalIntakeBetweenDirect(prevStart, prevEnd) ?: 0
            if (prevTotal >= goalMl) {
                streak++
            } else {
                break
            }
        }
        streak
    }

    suspend fun calculateLongestStreak(goalMl: Int, lookbackDays: Int = 365): Int = withContext(Dispatchers.IO) {
        val current = calculateCurrentStreak(goalMl)
        var longest = current
        var runningStreak = 0

        // Scan backwards through history to find the longest run of goal-reached days.
        // We start the scan "behind" the current streak so we don't double count it.
        var dayOffset = current
        var consecutiveMisses = 0

        while (dayOffset < lookbackDays && consecutiveMisses < 60) {
            val dayCal = Calendar.getInstance()
            dayCal.add(Calendar.DAY_OF_YEAR, -dayOffset)
            val dayStart = DateTimeUtils.getStartOfDay(dayCal.timeInMillis)
            val dayEnd = DateTimeUtils.getEndOfDay(dayCal.timeInMillis)
            val total = waterIntakeDao.getTotalIntakeBetweenDirect(dayStart, dayEnd) ?: 0

            if (total >= goalMl) {
                runningStreak++
                longest = maxOf(longest, runningStreak)
                consecutiveMisses = 0
            } else {
                runningStreak = 0
                consecutiveMisses++
            }
            dayOffset++
        }

        longest
    }

    private suspend fun checkAndUnlockAchievements(latestIntake: WaterIntake) {
        val allIntakes = waterIntakeDao.getAllIntakesDirect()
        val now = System.currentTimeMillis()

        // 1. First Drink
        if (allIntakes.isNotEmpty()) {
            unlockBadgeIfLocked("first_drink", now)
        }

        // 2. Early Bird (< 8:00 AM)
        val hour = DateTimeUtils.getHourOfDay(latestIntake.timestamp)
        if (hour < 8) {
            unlockBadgeIfLocked("early_bird", now)
        }

        // 3. Night Owl (> 8:00 PM / 20:00)
        if (hour >= 20) {
            unlockBadgeIfLocked("night_owl", now)
        }

        // 4. Check Streak Badges
        val goalMl = preferencesRepository.dailyGoalMl
        val streak = calculateCurrentStreak(goalMl)
        if (streak >= 3) {
            unlockBadgeIfLocked("3_day_streak", now)
        }
        if (streak >= 7) {
            unlockBadgeIfLocked("7_day_streak", now)
        }
        if (streak >= 30) {
            unlockBadgeIfLocked("goal_champion", now)
        }
    }

    private suspend fun unlockBadgeIfLocked(id: String, timestamp: Long) {
        val badge = achievementDao.getAchievementById(id)
        if (badge != null && !badge.isUnlocked) {
            achievementDao.setUnlocked(id, true, timestamp)
        }
    }

    suspend fun resetAllData() = withContext(Dispatchers.IO) {
        waterIntakeDao.deleteAll()
        userDao.deleteAll()
        achievementDao.deleteAll()
        achievementDao.insertAchievements(com.sania.hydromate.data.database.HydroMateDatabase.DEFAULT_ACHIEVEMENTS)
        preferencesRepository.clearAll()
    }
}
