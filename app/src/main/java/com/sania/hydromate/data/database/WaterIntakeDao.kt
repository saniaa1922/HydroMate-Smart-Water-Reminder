package com.sania.hydromate.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sania.hydromate.data.model.WaterIntake

@Dao
interface WaterIntakeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIntake(intake: WaterIntake): Long

    @Delete
    suspend fun deleteIntake(intake: WaterIntake)

    @Query("SELECT * FROM water_intakes ORDER BY timestamp DESC")
    fun getAllIntakes(): LiveData<List<WaterIntake>>

    @Query("SELECT * FROM water_intakes ORDER BY timestamp DESC")
    suspend fun getAllIntakesDirect(): List<WaterIntake>

    @Query("SELECT * FROM water_intakes WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp DESC")
    fun getIntakesBetween(startTime: Long, endTime: Long): LiveData<List<WaterIntake>>

    @Query("SELECT * FROM water_intakes WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp DESC")
    suspend fun getIntakesBetweenDirect(startTime: Long, endTime: Long): List<WaterIntake>

    @Query("SELECT SUM(amountMl) FROM water_intakes WHERE timestamp >= :startTime AND timestamp <= :endTime")
    fun getTotalIntakeBetween(startTime: Long, endTime: Long): LiveData<Int?>

    @Query("SELECT SUM(amountMl) FROM water_intakes WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun getTotalIntakeBetweenDirect(startTime: Long, endTime: Long): Int?

    @Query("DELETE FROM water_intakes")
    suspend fun deleteAll()
}
