package com.example.worker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class InstantJobAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val problemId = intent?.getStringExtra("problemId")
        Log.d("InstantJobAlarmReceiver", "Exact alarm fired for instant job expiry check, problemId=$problemId")
        InstantJobExpiryWorker.triggerImmediate(context)
    }
}
