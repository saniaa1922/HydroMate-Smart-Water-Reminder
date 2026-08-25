package com.sania.hydromate.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.sania.hydromate.data.database.HydroMateDatabase
import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import com.sania.hydromate.utils.Constants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuickLogReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val amount = intent?.getIntExtra(Constants.EXTRA_AMOUNT_ML, 250) ?: 250
        val appContext = context.applicationContext
        val scope = CoroutineScope(Dispatchers.IO)
        val database = HydroMateDatabase.getDatabase(appContext, scope)
        val prefs = PreferencesRepository(appContext)
        val repository = HydroMateRepository(
            database.userDao(),
            database.waterIntakeDao(),
            database.achievementDao(),
            prefs
        )

        // Request extra time from the system so the DB write can't be killed
        // mid-flight once onReceive() returns.
        val pendingResult = goAsync()
        scope.launch {
            try {
                repository.logIntake(
                    WaterIntake(
                        amountMl = amount,
                        timestamp = System.currentTimeMillis(),
                        beverageType = BeverageType.WATER.name,
                        note = "Quick log via notification"
                    )
                )
                // Cancel current notification on log
                NotificationHelper(appContext).cancelReminder()
            } finally {
                pendingResult.finish()
            }
        }
    }
}
