package com.codsoft.alarm.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.codsoft.alarm.R
import com.codsoft.alarm.data.AlarmModel

class AlarmAdapter(
    private val alarms: MutableList<AlarmModel>,
    private val onToggle: (AlarmModel, Boolean) -> Unit,
    private val onEdit: (AlarmModel, Int) -> Unit,
    private val onDelete: (AlarmModel, Int) -> Unit
) : RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder>() {

    class AlarmViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTime: TextView = view.findViewById(R.id.tvAlarmTime)
        val tvLabel: TextView = view.findViewById(R.id.tvAlarmLabel)
        val switchToggle: Switch = view.findViewById(R.id.switchAlarmToggle)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlarmViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_alarm, parent, false)
        return AlarmViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlarmViewHolder, position: Int) {
        val alarm = alarms[position]
        holder.tvTime.text = alarm.time
        holder.tvLabel.text = alarm.label
        
        holder.switchToggle.setOnCheckedChangeListener(null)
        holder.switchToggle.isChecked = alarm.isEnabled

        holder.switchToggle.setOnCheckedChangeListener { _, isChecked -> onToggle(alarm, isChecked) }
        holder.btnEdit.setOnClickListener { onEdit(alarm, position) }
        holder.btnDelete.setOnClickListener { onDelete(alarm, position) }
    }

    override fun getItemCount() = alarms.size
}