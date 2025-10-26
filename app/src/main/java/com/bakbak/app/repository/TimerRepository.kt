package com.bakbak.app.repository

import androidx.lifecycle.LiveData
import com.bakbak.app.data.dao.TimerDao
import com.bakbak.app.data.entity.Timer

class TimerRepository(private val timerDao: TimerDao) {
    
    val allTimers: LiveData<List<Timer>> = timerDao.getAllTimers()
    
    suspend fun insert(timer: Timer): Long {
        return timerDao.insertTimer(timer)
    }
    
    suspend fun update(timer: Timer) {
        timerDao.updateTimer(timer)
    }
    
    suspend fun delete(timer: Timer) {
        timerDao.deleteTimer(timer)
    }
    
    suspend fun updateRunning(timerId: Long, isRunning: Boolean) {
        timerDao.updateTimerRunning(timerId, isRunning)
    }
    
    suspend fun updatePaused(timerId: Long, isPaused: Boolean) {
        timerDao.updateTimerPaused(timerId, isPaused)
    }
    
    suspend fun updateRemaining(timerId: Long, remainingMs: Long) {
        timerDao.updateTimerRemaining(timerId, remainingMs)
    }
    
    suspend fun getRunningTimers(): List<Timer> {
        return timerDao.getRunningTimers()
    }
}