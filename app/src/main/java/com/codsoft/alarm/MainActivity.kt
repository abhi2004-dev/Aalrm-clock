package com.codsoft.alarm

import android.app.AlarmManager
import android.app.AlertDialog
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codsoft.alarm.data.AlarmDatabase
import com.codsoft.alarm.data.AlarmModel
import com.codsoft.alarm.ui.AlarmAdapter
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var alarmList: MutableList<AlarmModel>
    private lateinit var adapter: AlarmAdapter
    
    // Temporary variables for the dialog
    private var currentEditToneUri: String? = null
    private var btnRingtoneRef: Button? = null

    private val ringtonePickerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val uri: Uri? = result.data?.getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI)
            if (uri != null) {
                currentEditToneUri = uri.toString()
                btnRingtoneRef?.text = "Ringtone Selected ✓"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        window.decorView.setBackgroundColor(android.graphics.Color.parseColor("#121212"))

        val tvTime = findViewById<TextView>(R.id.tvCurrentTime)
        tvTime.setTextColor(android.graphics.Color.WHITE)
        val tvDate = findViewById<TextView>(R.id.tvCurrentDate)
        tvDate.setTextColor(android.graphics.Color.LTGRAY)
        
        tvDate.text = SimpleDateFormat("EEEE, MMM dd", Locale.getDefault()).format(Date())
        tvTime.text = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())

        alarmList = AlarmDatabase.loadAlarms(this)
        
        adapter = AlarmAdapter(alarmList, 
            onToggle = { alarm, isChecked ->
                alarm.isEnabled = isChecked
                saveAndRefresh()
                toggleSystemAlarm(alarm)
            },
            onEdit = { alarm, _ -> showAlarmDialog(alarm) },
            onDelete = { alarm, position ->
                alarmList.removeAt(position)
                alarm.isEnabled = false
                toggleSystemAlarm(alarm)
                saveAndRefresh()
                Toast.makeText(this, "Alarm Deleted", Toast.LENGTH_SHORT).show()
            }
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewAlarms)
        recyclerView.layoutManager = LinearLayoutManager(this) // Switched back to rectangles
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAddAlarm).setOnClickListener {
            showAlarmDialog(null)
        }
    }

    private fun showAlarmDialog(existingAlarm: AlarmModel?) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_alarm_edit, null)
        val btnPickTime = dialogView.findViewById<Button>(R.id.btnPickTime)
        val etLabel = dialogView.findViewById<EditText>(R.id.etAlarmLabel)
        val btnPickRingtone = dialogView.findViewById<Button>(R.id.btnPickRingtone)
        val btnSave = dialogView.findViewById<Button>(R.id.btnSave)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        // Set Default Tone (or existing tone)
        currentEditToneUri = existingAlarm?.toneUri ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM).toString()
        btnRingtoneRef = btnPickRingtone

        var editHour = existingAlarm?.hour ?: Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        var editMinute = existingAlarm?.minute ?: Calendar.getInstance().get(Calendar.MINUTE)
        
        fun updateTimeText() {
            val cal = Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, editHour); set(Calendar.MINUTE, editMinute) }
            btnPickTime.text = "Time: " + SimpleDateFormat("hh:mm a", Locale.getDefault()).format(cal.time)
        }
        updateTimeText()
        
        etLabel.setText(existingAlarm?.label ?: "")

        val dialog = AlertDialog.Builder(this).setView(dialogView).create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        btnPickTime.setOnClickListener {
            TimePickerDialog(this, { _, h, m ->
                editHour = h
                editMinute = m
                updateTimeText()
            }, editHour, editMinute, false).show()
        }

        btnPickRingtone.setOnClickListener {
            val intent = Intent(RingtoneManager.ACTION_RINGTONE_PICKER).apply {
                putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, RingtoneManager.TYPE_ALARM)
                putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true)
                putExtra(RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, Uri.parse(currentEditToneUri))
            }
            ringtonePickerLauncher.launch(intent)
        }

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnSave.setOnClickListener {
            val cal = Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, editHour); set(Calendar.MINUTE, editMinute) }
            val formattedTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(cal.time)
            val finalLabel = etLabel.text.toString().ifEmpty { "Alarm" }

            if (existingAlarm == null) {
                val newAlarm = AlarmModel(
                    id = System.currentTimeMillis().toInt(),
                    time = formattedTime,
                    label = finalLabel,
                    isEnabled = true,
                    hour = editHour,
                    minute = editMinute,
                    toneUri = currentEditToneUri
                )
                alarmList.add(newAlarm)
                toggleSystemAlarm(newAlarm)
            } else {
                existingAlarm.hour = editHour
                existingAlarm.minute = editMinute
                existingAlarm.time = formattedTime
                existingAlarm.label = finalLabel
                existingAlarm.toneUri = currentEditToneUri
                existingAlarm.isEnabled = true
                toggleSystemAlarm(existingAlarm)
            }
            saveAndRefresh()
            dialog.dismiss()
        }
        dialog.show()
    }

    private fun saveAndRefresh() {
        AlarmDatabase.saveAlarms(this, alarmList)
        adapter.notifyDataSetChanged()
    }

    private fun toggleSystemAlarm(alarm: AlarmModel) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, AlarmReceiver::class.java).apply {
            putExtra("TONE_URI", alarm.toneUri)
        }
        val pendingIntent = PendingIntent.getBroadcast(this, alarm.id, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)

        if (alarm.isEnabled) {
            val calendar = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, alarm.hour)
                set(Calendar.MINUTE, alarm.minute)
                set(Calendar.SECOND, 0)
                if (timeInMillis <= System.currentTimeMillis()) add(Calendar.DAY_OF_YEAR, 1)
            }
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calendar.timeInMillis, pendingIntent)
        } else {
            alarmManager.cancel(pendingIntent)
        }
    }
}