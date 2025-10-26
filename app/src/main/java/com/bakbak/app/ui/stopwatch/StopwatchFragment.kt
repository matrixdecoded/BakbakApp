package com.bakbak.app.ui.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.bakbak.app.databinding.FragmentStopwatchBinding
import com.bakbak.app.ui.stopwatch.adapter.LapTimeAdapter

class StopwatchFragment : Fragment() {

    private var _binding: FragmentStopwatchBinding? = null
    private val binding get() = _binding!!
    
    private val handler = Handler(Looper.getMainLooper())
    private var startTime = 0L
    private var elapsedTime = 0L
    private var isRunning = false
    private val lapTimes = mutableListOf<Long>()
    private lateinit var lapAdapter: LapTimeAdapter
    
    private val updateRunnable = object : Runnable {
        override fun run() {
            if (isRunning) {
                val currentTime = System.currentTimeMillis()
                val totalElapsed = elapsedTime + (currentTime - startTime)
                updateTimeDisplay(totalElapsed)
                handler.postDelayed(this, 10) // Update every 10ms for smooth display
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStopwatchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupClickListeners()
        updateTimeDisplay(0)
        updateButtons()
    }
    
    private fun setupRecyclerView() {
        lapAdapter = LapTimeAdapter()
        binding.recyclerViewLaps.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = lapAdapter
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonStart.setOnClickListener {
            if (isRunning) {
                stopStopwatch()
            } else {
                startStopwatch()
            }
        }
        
        binding.buttonLap.setOnClickListener {
            if (isRunning) {
                addLapTime()
            } else {
                resetStopwatch()
            }
        }
    }
    
    private fun startStopwatch() {
        startTime = System.currentTimeMillis()
        isRunning = true
        handler.post(updateRunnable)
        updateButtons()
    }
    
    private fun stopStopwatch() {
        if (isRunning) {
            elapsedTime += System.currentTimeMillis() - startTime
            isRunning = false
            handler.removeCallbacks(updateRunnable)
            updateButtons()
        }
    }
    
    private fun resetStopwatch() {
        elapsedTime = 0L
        lapTimes.clear()
        lapAdapter.submitList(emptyList())
        updateTimeDisplay(0)
        updateButtons()
    }
    
    private fun addLapTime() {
        val currentTime = System.currentTimeMillis()
        val totalElapsed = elapsedTime + (currentTime - startTime)
        lapTimes.add(0, totalElapsed) // Add to beginning of list
        lapAdapter.submitList(lapTimes.toList())
    }
    
    private fun updateTimeDisplay(timeMs: Long) {
        val minutes = (timeMs / 60000).toInt()
        val seconds = ((timeMs % 60000) / 1000).toInt()
        val milliseconds = ((timeMs % 1000) / 10).toInt()
        
        binding.textStopwatchTime.text = String.format("%02d:%02d:%02d", minutes, seconds, milliseconds)
    }
    
    private fun updateButtons() {
        binding.buttonStart.text = if (isRunning) "Stop" else "Start"
        binding.buttonLap.text = if (isRunning) "Lap" else "Reset"
        binding.buttonLap.isEnabled = isRunning || elapsedTime > 0
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(updateRunnable)
        _binding = null
    }
}