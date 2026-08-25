package com.sania.hydromate.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val weightKg: Float,
    val dailyGoalMl: Int,
    val wakeupTime: String = "07:00",
    val sleepTime: String = "23:00",
    val reminderIntervalMinutes: Int = 60,
    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
