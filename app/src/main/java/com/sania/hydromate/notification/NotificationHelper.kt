package com.sania.hydromate.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.sania.hydromate.R
import com.sania.hydromate.ui.MainActivity
import com.sania.hydromate.utils.Constants

class NotificationHelper(private val context: Context) {

    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                Constants.NOTIFICATION_CHANNEL_ID,
                context.getString(R.string.notification_channel_name),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = context.getString(R.string.notification_channel_desc)
                enableVibration(true)
                setShowBadge(true)
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showHydrationReminder() {
        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val openAppPendingIntent = PendingIntent.getActivity(
            context,
            0,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Action: Drink 250ml
        val quickLog250Intent = Intent(context, QuickLogReceiver::class.java).apply {
            action = Constants.ACTION_QUICK_LOG
            putExtra(Constants.EXTRA_AMOUNT_ML, 250)
        }
        val quickLog250PendingIntent = PendingIntent.getBroadcast(
            context,
            250,
            quickLog250Intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Action: Drink 500ml
        val quickLog500Intent = Intent(context, QuickLogReceiver::class.java).apply {
            action = Constants.ACTION_QUICK_LOG
            putExtra(Constants.EXTRA_AMOUNT_ML, 500)
        }
        val quickLog500PendingIntent = PendingIntent.getBroadcast(
            context,
            500,
            quickLog500Intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, Constants.NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_water_drop)
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(context.getString(R.string.notification_body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(openAppPendingIntent)
            .addAction(
                R.drawable.ic_water_drop,
                context.getString(R.string.action_drink_250),
                quickLog250PendingIntent
            )
            .addAction(
                R.drawable.ic_bottle,
                context.getString(R.string.action_drink_500),
                quickLog500PendingIntent
            )
            .build()

        notificationManager.notify(Constants.NOTIFICATION_ID, notification)
    }

    fun cancelReminder() {
        notificationManager.cancel(Constants.NOTIFICATION_ID)
    }
}
