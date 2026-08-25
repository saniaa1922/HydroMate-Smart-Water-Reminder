package com.sania.hydromate.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.sania.hydromate.utils.Constants

class PreferencesRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)

    var isOnboardingCompleted: Boolean
        get() = prefs.getBoolean(Constants.KEY_ONBOARDING_COMPLETED, false)
        set(value) = prefs.edit().putBoolean(Constants.KEY_ONBOARDING_COMPLETED, value).apply()

    var userName: String
        get() = prefs.getString(Constants.KEY_USER_NAME, "Alex") ?: "Alex"
        set(value) = prefs.edit().putString(Constants.KEY_USER_NAME, value).apply()

    var userWeight: Float
        get() = prefs.getFloat(Constants.KEY_USER_WEIGHT, Constants.DEFAULT_WEIGHT_KG)
        set(value) = prefs.edit().putFloat(Constants.KEY_USER_WEIGHT, value).apply()

    var dailyGoalMl: Int
        get() = prefs.getInt(Constants.KEY_DAILY_GOAL_ML, Constants.DEFAULT_GOAL_ML)
        set(value) = prefs.edit().putInt(Constants.KEY_DAILY_GOAL_ML, value).apply()

    var notificationsEnabled: Boolean
        get() = prefs.getBoolean(Constants.KEY_NOTIFICATIONS_ENABLED, true)
        set(value) = prefs.edit().putBoolean(Constants.KEY_NOTIFICATIONS_ENABLED, value).apply()

    var reminderIntervalMinutes: Int
        get() = prefs.getInt(Constants.KEY_REMINDER_INTERVAL, Constants.DEFAULT_INTERVAL_MINUTES)
        set(value) = prefs.edit().putInt(Constants.KEY_REMINDER_INTERVAL, value).apply()

    var wakeupTime: String
        get() = prefs.getString(Constants.KEY_WAKEUP_TIME, "07:00") ?: "07:00"
        set(value) = prefs.edit().putString(Constants.KEY_WAKEUP_TIME, value).apply()

    var sleepTime: String
        get() = prefs.getString(Constants.KEY_SLEEP_TIME, "23:00") ?: "23:00"
        set(value) = prefs.edit().putString(Constants.KEY_SLEEP_TIME, value).apply()

    var isDarkMode: Boolean
        get() = prefs.getBoolean(Constants.KEY_DARK_MODE, false)
        set(value) = prefs.edit().putBoolean(Constants.KEY_DARK_MODE, value).apply()

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
