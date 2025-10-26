package com.bakbak.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.bakbak.app.data.entity.Timer

@Dao
interface TimerDao {
    
    @Query("SELECT * FROM timers ORDER BY createdAt DESC")
    fun getAllTimers(): LiveData<List<Timer>>
    
    @Query("SELECT * FROM timers WHERE id = :id")
    suspend fun getTimerById(id: Long): Timer?
    
    @Query("SELECT * FROM timers WHERE isRunning = 1")
    suspend fun getRunningTimers(): List<Timer>
    
    @Insert
    suspend fun insertTimer(timer: Timer): Long
    
    @Update
    suspend fun updateTimer(timer: Timer)
    
    @Delete
    suspend fun deleteTimer(timer: Timer)
    
    @Query("UPDATE timers SET isRunning = :isRunning WHERE id = :id")
    suspend fun updateTimerRunning(id: Long, isRunning: Boolean)
    
    @Query("UPDATE timers SET isPaused = :isPaused WHERE id = :id")
    suspend fun updateTimerPaused(id: Long, isPaused: Boolean)
    
    @Query("UPDATE timers SET remainingMs = :remainingMs WHERE id = :id")
    suspend fun updateTimerRemaining(id: Long, remainingMs: Long)
}