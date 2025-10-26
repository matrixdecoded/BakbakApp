package com.bakbak.app.ui.alarms.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bakbak.app.data.entity.Alarm
import com.bakbak.app.databinding.ItemAlarmBinding

class AlarmAdapter(
    private val onAlarmToggle: (Alarm, Boolean) -> Unit,
    private val onAlarmEdit: (Alarm) -> Unit,
    private val onAlarmDelete: (Alarm) -> Unit
) : ListAdapter<Alarm, AlarmAdapter.AlarmViewHolder>(AlarmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlarmViewHolder {
        val binding = ItemAlarmBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AlarmViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AlarmViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AlarmViewHolder(private val binding: ItemAlarmBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(alarm: Alarm) {
            binding.apply {
                textAlarmTime.text = String.format("%02d:%02d", alarm.hour, alarm.minute)
                textAlarmLabel.text = alarm.label.ifEmpty { "Alarm" }
                switchAlarmEnabled.isChecked = alarm.isEnabled
                
                // Format repeat days
                val repeatDays = if (alarm.repeatDays.isNotEmpty()) {
                    alarm.repeatDays.split(",").joinToString(", ")
                } else {
                    "Once"
                }
                textRepeatDays.text = repeatDays
                
                switchAlarmEnabled.setOnCheckedChangeListener { _, isChecked ->
                    onAlarmToggle(alarm, isChecked)
                }
                
                buttonEditAlarm.setOnClickListener {
                    onAlarmEdit(alarm)
                }
                
                buttonDeleteAlarm.setOnClickListener {
                    onAlarmDelete(alarm)
                }
            }
        }
    }

    class AlarmDiffCallback : DiffUtil.ItemCallback<Alarm>() {
        override fun areItemsTheSame(oldItem: Alarm, newItem: Alarm): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Alarm, newItem: Alarm): Boolean {
            return oldItem == newItem
        }
    }
}