package com.codsoft.alarm

import android.content.Context
import android.content.Intent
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
    private var ringtone: Ringtone? = null
    private var vibrator: Vibrator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm_ringing)

        val tvTime = findViewById<TextView>(R.id.tvRingingTime)
        tvTime.text = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())

        // Safely parse custom tone or fallback to default alarm sound
        val toneString = intent.getStringExtra("TONE_URI")
        val alarmUri = if (toneString != null) Uri.parse(toneString) else {
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM) ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        }
        
        // Safely assign and play audio
        ringtone = RingtoneManager.getRingtone(applicationContext, alarmUri)
        ringtone?.play()

        // Safely assign and trigger vibration
        vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator?
        vibrator?.vibrate(longArrayOf(0, 1000, 1000), 0)

        findViewById<Button>(R.id.btnDismiss).setOnClickListener { stopAlarmAndClose() }
        
        // Snooze currently behaves identically to dismiss for prototyping
        findViewById<Button>(R.id.btnSnooze).setOnClickListener { stopAlarmAndClose() }
    }

    private fun stopAlarmAndClose() {
        try {
            ringtone?.let {
                if (it.isPlaying) {
                    it.stop()
                }
            }
            vibrator?.cancel()
        } catch (e: Exception) {
            e.printStackTrace() // Catch any unexpected media player errors
        } finally {
            // Relaunch the Main Activity so the app stays open on screen
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
            
            // Destroy the ringing screen bubble
            finish() 
        }
    }
}