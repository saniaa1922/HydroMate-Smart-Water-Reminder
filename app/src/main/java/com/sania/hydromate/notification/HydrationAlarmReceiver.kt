package com.sania.hydromate.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.sania.hydromate.data.repository.PreferencesRepository
import com.sania.hydromate.worker.ReminderScheduler

class HydrationAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val prefs = PreferencesRepository(context)
        if (prefs.notificationsEnabled) {
            val helper = NotificationHelper(context)
            helper.showHydrationReminder()

            // Reschedule next alarm
            ReminderScheduler.scheduleExactAlarm(context, prefs.reminderIntervalMinutes)
        }
    }
}
