package com.bakbak.app.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.bakbak.app.data.dao.AlarmDao
import com.bakbak.app.data.dao.TimerDao
import com.bakbak.app.data.entity.Alarm
import com.bakbak.app.data.entity.Timer
import com.bakbak.app.data.entity.SoundType

@Database(
    entities = [Alarm::class, Timer::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class BakBakDatabase : RoomDatabase() {
    
    abstract fun alarmDao(): AlarmDao
    abstract fun timerDao(): TimerDao
    
    companion object {
        @Volatile
        private var INSTANCE: BakBakDatabase? = null
        
        fun getDatabase(context: Context): BakBakDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BakBakDatabase::class.java,
                    "bakbak_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}