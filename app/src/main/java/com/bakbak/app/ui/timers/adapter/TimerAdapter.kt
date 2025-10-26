package com.bakbak.app.ui.timers.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bakbak.app.data.entity.Timer
import com.bakbak.app.databinding.ItemTimerBinding

class TimerAdapter(
    private val onTimerStart: (Timer) -> Unit,
    private val onTimerPause: (Timer) -> Unit,
    private val onTimerReset: (Timer) -> Unit,
    private val onTimerEdit: (Timer) -> Unit,
    private val onTimerDelete: (Timer) -> Unit
) : ListAdapter<Timer, TimerAdapter.TimerViewHolder>(TimerDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimerViewHolder {
        val binding = ItemTimerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TimerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TimerViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TimerViewHolder(private val binding: ItemTimerBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(timer: Timer) {
            binding.apply {
                textTimerLabel.text = timer.label.ifEmpty { "Timer" }
                
                // Format remaining time
                val remainingSeconds = (timer.remainingMs / 1000).toInt()
                val hours = remainingSeconds / 3600
                val minutes = (remainingSeconds % 3600) / 60
                val seconds = remainingSeconds % 60
                textTimerTime.text = String.format("%02d:%02d:%02d", hours, minutes, seconds)
                
                // Update button states
                when {
                    timer.isRunning -> {
                        buttonStartPause.text = "Pause"
                        buttonStartPause.setOnClickListener { onTimerPause(timer) }
                    }
                    timer.isPaused -> {
                        buttonStartPause.text = "Resume"
                        buttonStartPause.setOnClickListener { onTimerStart(timer) }
                    }
                    else -> {
                        buttonStartPause.text = "Start"
                        buttonStartPause.setOnClickListener { onTimerStart(timer) }
                    }
                }
                
                buttonReset.setOnClickListener { onTimerReset(timer) }
                buttonEditTimer.setOnClickListener { onTimerEdit(timer) }
                buttonDeleteTimer.setOnClickListener { onTimerDelete(timer) }
                
                // Show progress
                val progress = if (timer.totalDurationMs > 0) {
                    ((timer.totalDurationMs - timer.remainingMs) * 100 / timer.totalDurationMs).toInt()
                } else {
                    0
                }
                progressTimer.progress = progress
            }
        }
    }

    class TimerDiffCallback : DiffUtil.ItemCallback<Timer>() {
        override fun areItemsTheSame(oldItem: Timer, newItem: Timer): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Timer, newItem: Timer): Boolean {
            return oldItem == newItem
        }
    }
}