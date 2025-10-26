package com.bakbak.app.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.bakbak.app.services.AlarmService

class AlarmReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context?, intent: Intent?) {
        context?.let {
            val serviceIntent = Intent(it, AlarmService::class.java).apply {
                putExtras(intent?.extras ?: return)
            }
            it.startForegroundService(serviceIntent)
        }
    }
}