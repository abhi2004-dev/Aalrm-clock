package com.codsoft.alarm

import android.content.Context
import android.media.Ringtone
import android.media.RingtoneManager
import android.net.Uri
import android.os.Bundle
import android.os.Vibrator
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class AlarmRingingActivity : AppCompatActivity() {
    private lateinit var ringtone: Ringtone
    private lateinit var vibrator: Vibrator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm_ringing)

        val tvTime = findViewById<TextView>(R.id.tvRingingTime)
        tvTime.text = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())

        // Get custom tone from intent, fallback to default if missing
        val toneString = intent.getStringExtra("TONE_URI")
        val alarmUri = if (toneString != null) Uri.parse(toneString) else {
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM) ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        }
        
        ringtone = RingtoneManager.getRingtone(applicationContext, alarmUri)
        ringtone.play()

        vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(longArrayOf(0, 1000, 1000), 0)

        findViewById<Button>(R.id.btnDismiss).setOnClickListener { stopAlarmAndClose() }
        findViewById<Button>(R.id.btnSnooze).setOnClickListener { stopAlarmAndClose() }
    }

    private fun stopAlarmAndClose() {
        if (::ringtone.isInitialized && ringtone.isPlaying) ringtone.stop()
        if (::vibrator.isInitialized) vibrator.cancel()
        finish()
    }
}