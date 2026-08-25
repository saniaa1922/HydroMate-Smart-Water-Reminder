package com.sania.hydromate.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.sania.hydromate.data.model.Achievement

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements")
    fun getAllAchievements(): LiveData<List<Achievement>>

    @Query("SELECT * FROM achievements")
    suspend fun getAllAchievementsDirect(): List<Achievement>

    @Query("SELECT * FROM achievements WHERE id = :id LIMIT 1")
    suspend fun getAchievementById(id: String): Achievement?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievements(achievements: List<Achievement>)

    @Update
    suspend fun updateAchievement(achievement: Achievement)

    @Query("UPDATE achievements SET isUnlocked = :unlocked, unlockedAt = :unlockedAt WHERE id = :id")
    suspend fun setUnlocked(id: String, unlocked: Boolean, unlockedAt: Long?)

    @Query("DELETE FROM achievements")
    suspend fun deleteAll()
}
