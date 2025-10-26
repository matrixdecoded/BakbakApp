package com.bakbak.app.ui.stopwatch.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bakbak.app.databinding.ItemLapTimeBinding

class LapTimeAdapter : ListAdapter<Long, LapTimeAdapter.LapTimeViewHolder>(LapTimeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LapTimeViewHolder {
        val binding = ItemLapTimeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LapTimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LapTimeViewHolder, position: Int) {
        holder.bind(getItem(position), position + 1)
    }

    class LapTimeViewHolder(private val binding: ItemLapTimeBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(timeMs: Long, lapNumber: Int) {
            val minutes = (timeMs / 60000).toInt()
            val seconds = ((timeMs % 60000) / 1000).toInt()
            val milliseconds = ((timeMs % 1000) / 10).toInt()
            
            binding.textLapNumber.text = "Lap $lapNumber"
            binding.textLapTime.text = String.format("%02d:%02d:%02d", minutes, seconds, milliseconds)
        }
    }

    class LapTimeDiffCallback : DiffUtil.ItemCallback<Long>() {
        override fun areItemsTheSame(oldItem: Long, newItem: Long): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Long, newItem: Long): Boolean {
            return oldItem == newItem
        }
    }
}