package com.bakbak.app.ui.alarms

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.bakbak.app.data.database.BakBakDatabase
import com.bakbak.app.data.entity.Alarm
import com.bakbak.app.repository.AlarmRepository
import kotlinx.coroutines.launch

class AlarmsViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: AlarmRepository
    val alarms: LiveData<List<Alarm>>
    
    init {
        val alarmDao = BakBakDatabase.getDatabase(application).alarmDao()
        repository = AlarmRepository(alarmDao)
        alarms = repository.allAlarms
    }
    
    fun insertAlarm(alarm: Alarm) = viewModelScope.launch {
        repository.insert(alarm)
    }
    
    fun updateAlarm(alarm: Alarm) = viewModelScope.launch {
        repository.update(alarm)
    }
    
    fun deleteAlarm(alarm: Alarm) = viewModelScope.launch {
        repository.delete(alarm)
    }
    
    fun toggleAlarm(alarm: Alarm, isEnabled: Boolean) = viewModelScope.launch {
        repository.updateEnabled(alarm.id, isEnabled)
    }
}