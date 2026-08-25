package com.sania.hydromate.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.sania.hydromate.R
import com.sania.hydromate.data.model.Achievement
import com.sania.hydromate.data.model.User
import com.sania.hydromate.data.model.WaterIntake
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [User::class, WaterIntake::class, Achievement::class],
    version = 1,
    exportSchema = false
)
abstract class HydroMateDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun waterIntakeDao(): WaterIntakeDao
    abstract fun achievementDao(): AchievementDao

    companion object {
        @Volatile
        private var INSTANCE: HydroMateDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): HydroMateDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HydroMateDatabase::class.java,
                    "hydromate_database"
                )
                    .addCallback(DatabaseCallback(scope))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        val DEFAULT_ACHIEVEMENTS = listOf(
            Achievement(
                id = "first_drink",
                title = "First Drink",
                description = "Logged your first glass of water.",
                iconRes = R.drawable.ic_water_drop,
                requirementCount = 1
            ),
            Achievement(
                id = "3_day_streak",
                title = "3 Day Streak",
                description = "Hit your goal 3 days in a row.",
                iconRes = R.drawable.ic_fire,
                requirementCount = 3
            ),
            Achievement(
                id = "7_day_streak",
                title = "7 Day Streak",
                description = "Hit your goal 7 days in a row.",
                iconRes = R.drawable.ic_trophy,
                requirementCount = 7
            ),
            Achievement(
                id = "goal_champion",
                title = "Goal Champion",
                description = "Hit your daily goal 30 times.",
                iconRes = R.drawable.ic_star,
                requirementCount = 30
            ),
            Achievement(
                id = "early_bird",
                title = "Early Hydration",
                description = "Logged water before 8:00 AM.",
                iconRes = R.drawable.ic_schedule,
                requirementCount = 1
            ),
            Achievement(
                id = "night_owl",
                title = "Evening Care",
                description = "Logged water after 8:00 PM.",
                iconRes = R.drawable.ic_cup,
                requirementCount = 1
            )
        )
    }

    private class DatabaseCallback(
        private val scope: CoroutineScope
    ) : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDefaultData(database.achievementDao())
                }
            }
        }

        override fun onOpen(db: SupportSQLiteDatabase) {
            super.onOpen(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDefaultData(database.achievementDao())
                }
            }
        }

        suspend fun populateDefaultData(achievementDao: AchievementDao) {
            achievementDao.insertAchievements(DEFAULT_ACHIEVEMENTS)
        }
    }
}
