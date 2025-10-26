package com.bakbak.app.services

import android.app.*
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.bakbak.app.MainActivity
import com.bakbak.app.R

class TimerService : Service() {
    
    private var mediaPlayer: MediaPlayer? = null
    private val CHANNEL_ID = "TimerChannel"
    private val NOTIFICATION_ID = 1002
    
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val timerId = intent?.getLongExtra("timer_id", -1) ?: -1
        val timerLabel = intent?.getStringExtra("timer_label") ?: "Timer"
        val soundUri = intent?.getStringExtra("sound_uri")
        
        startForeground(NOTIFICATION_ID, createNotification(timerLabel))
        playTimerSound(soundUri)
        
        return START_NOT_STICKY
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Timer Notifications",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notifications for completed timers"
            setSound(null, null) // We'll handle sound separately
        }
        
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)
    }
    
    private fun createNotification(timerLabel: String): Notification {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        
        val dismissIntent = Intent(this, TimerService::class.java).apply {
            action = "DISMISS_TIMER"
        }
        val dismissPendingIntent = PendingIntent.getService(this, 0, dismissIntent, PendingIntent.FLAG_IMMUTABLE)
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(timerLabel)
            .setContentText("Timer finished")
            .setSmallIcon(R.drawable.ic_timer_24)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .addAction(R.drawable.ic_delete_24, "Dismiss", dismissPendingIntent)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setFullScreenIntent(pendingIntent, true)
            .build()
    }
    
    private fun playTimerSound(soundUri: String?) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                if (soundUri != null) {
                    setDataSource(this@TimerService, Uri.parse(soundUri))
                } else {
                    // Use default notification sound
                    setDataSource(this@TimerService, android.provider.Settings.System.DEFAULT_NOTIFICATION_URI)
                }
                isLooping = true
                prepare()
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}