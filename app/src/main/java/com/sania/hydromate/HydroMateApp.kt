package com.sania.hydromate

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.sania.hydromate.data.database.HydroMateDatabase
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import com.sania.hydromate.notification.NotificationHelper
import com.sania.hydromate.viewmodel.ViewModelFactory
import com.sania.hydromate.worker.ReminderScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class HydroMateApp : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    val database by lazy { HydroMateDatabase.getDatabase(this, applicationScope) }
    val preferencesRepository by lazy { PreferencesRepository(this) }
    val repository by lazy {
        HydroMateRepository(
            database.userDao(),
            database.waterIntakeDao(),
            database.achievementDao(),
            preferencesRepository
        )
    }
    val viewModelFactory by lazy {
        ViewModelFactory(repository, preferencesRepository)
    }

    override fun onCreate() {
        super.onCreate()

        // Apply saved dark mode theme
        if (preferencesRepository.isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        // Initialize Notification Channels
        val notificationHelper = NotificationHelper(this)
        notificationHelper.createNotificationChannel()

        // Schedule periodic reminders if enabled
        if (preferencesRepository.isOnboardingCompleted && preferencesRepository.notificationsEnabled) {
            ReminderScheduler.scheduleWorkManagerReminders(
                this,
                preferencesRepository.reminderIntervalMinutes
            )
            ReminderScheduler.scheduleExactAlarm(
                this,
                preferencesRepository.reminderIntervalMinutes
            )
        }
    }
}
