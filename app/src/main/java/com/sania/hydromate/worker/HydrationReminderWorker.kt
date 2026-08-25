package com.sania.hydromate.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.sania.hydromate.data.repository.PreferencesRepository
import com.sania.hydromate.notification.NotificationHelper

class HydrationReminderWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val prefs = PreferencesRepository(context)
        if (prefs.notificationsEnabled) {
            val helper = NotificationHelper(context)
            helper.showHydrationReminder()
        }
        return Result.success()
    }
}
