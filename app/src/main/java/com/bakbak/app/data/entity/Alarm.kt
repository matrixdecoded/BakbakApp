package com.bakbak.app.data.entity

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "alarms")
data class Alarm(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val hour: Int,
    val minute: Int,
    val label: String = "",
    val isEnabled: Boolean = true,
    val repeatDays: String = "", // Comma-separated days (e.g., "MON,TUE,WED")
    val soundUri: String? = null, // URI to custom sound file
    val soundType: SoundType = SoundType.DEFAULT,
    val vibrate: Boolean = true,
    val snoozeEnabled: Boolean = true,
    val snoozeDuration: Int = 10 // minutes
) : Parcelable

@Parcelize
enum class SoundType : Parcelable {
    DEFAULT,
    RECORDED,
    FROM_GALLERY
}