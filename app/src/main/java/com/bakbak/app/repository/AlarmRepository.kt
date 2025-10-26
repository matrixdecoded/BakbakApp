package com.bakbak.app.repository

import androidx.lifecycle.LiveData
import com.bakbak.app.data.dao.AlarmDao
import com.bakbak.app.data.entity.Alarm

class AlarmRepository(private val alarmDao: AlarmDao) {
    
    val allAlarms: LiveData<List<Alarm>> = alarmDao.getAllAlarms()
    
    suspend fun insert(alarm: Alarm): Long {
        return alarmDao.insertAlarm(alarm)
    }
    
    suspend fun update(alarm: Alarm) {
        alarmDao.updateAlarm(alarm)
    }
    
    suspend fun delete(alarm: Alarm) {
        alarmDao.deleteAlarm(alarm)
    }
    
    suspend fun updateEnabled(alarmId: Long, isEnabled: Boolean) {
        alarmDao.updateAlarmEnabled(alarmId, isEnabled)
    }
    
    suspend fun getEnabledAlarms(): List<Alarm> {
        return alarmDao.getEnabledAlarms()
    }
}