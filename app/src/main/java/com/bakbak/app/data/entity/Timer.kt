package com.bakbak.app.data.entity

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "timers")
data class Timer(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val label: String = "",
    val hours: Int = 0,
    val minutes: Int = 0,
    val seconds: Int = 0,
    val totalDurationMs: Long = 0, // Total duration in milliseconds
    val remainingMs: Long = 0, // Remaining time in milliseconds
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val soundUri: String? = null,
    val soundType: SoundType = SoundType.DEFAULT,
    val vibrate: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable
