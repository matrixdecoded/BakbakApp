package com.bakbak.app.ui.timers

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.bakbak.app.data.database.BakBakDatabase
import com.bakbak.app.data.entity.Timer
import com.bakbak.app.repository.TimerRepository
import kotlinx.coroutines.launch

class TimersViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: TimerRepository
    val timers: LiveData<List<Timer>>
    
    init {
        val timerDao = BakBakDatabase.getDatabase(application).timerDao()
        repository = TimerRepository(timerDao)
        timers = repository.allTimers
    }
    
    fun insertTimer(timer: Timer) = viewModelScope.launch {
        repository.insert(timer)
    }
    
    fun updateTimer(timer: Timer) = viewModelScope.launch {
        repository.update(timer)
    }
    
    fun deleteTimer(timer: Timer) = viewModelScope.launch {
        repository.delete(timer)
    }
    
    fun startTimer(timer: Timer) = viewModelScope.launch {
        val updatedTimer = timer.copy(isRunning = true, isPaused = false)
        repository.update(updatedTimer)
    }
    
    fun pauseTimer(timer: Timer) = viewModelScope.launch {
        val updatedTimer = timer.copy(isRunning = false, isPaused = true)
        repository.update(updatedTimer)
    }
    
    fun resetTimer(timer: Timer) = viewModelScope.launch {
        val updatedTimer = timer.copy(
            isRunning = false,
            isPaused = false,
            remainingMs = timer.totalDurationMs
        )
        repository.update(updatedTimer)
    }
}