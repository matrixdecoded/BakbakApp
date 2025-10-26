package com.bakbak.app.data.database

import androidx.room.TypeConverter
import com.bakbak.app.data.entity.SoundType

class Converters {
    
    @TypeConverter
    fun fromSoundType(value: SoundType): String {
        return value.name
    }
    
    @TypeConverter
    fun toSoundType(value: String): SoundType {
        return try {
            SoundType.valueOf(value)
        } catch (e: IllegalArgumentException) {
            SoundType.DEFAULT
        }
    }
}