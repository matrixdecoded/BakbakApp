package com.bakbak.app.ui.clock

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bakbak.app.databinding.FragmentClockBinding
import java.text.SimpleDateFormat
import java.util.*

class ClockFragment : Fragment() {

    private var _binding: FragmentClockBinding? = null
    private val binding get() = _binding!!
    
    private val handler = Handler(Looper.getMainLooper())
    private lateinit var timeUpdater: Runnable

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClockBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        timeUpdater = object : Runnable {
            override fun run() {
                updateTime()
                handler.postDelayed(this, 1000) // Update every second
            }
        }
    }
    
    override fun onResume() {
        super.onResume()
        handler.post(timeUpdater)
    }
    
    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(timeUpdater)
    }
    
    private fun updateTime() {
        val calendar = Calendar.getInstance()
        
        // Update time
        val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        binding.textCurrentTime.text = timeFormat.format(calendar.time)
        
        // Update date
        val dateFormat = SimpleDateFormat("EEEE, MMMM dd, yyyy", Locale.getDefault())
        binding.textCurrentDate.text = dateFormat.format(calendar.time)
        
        // Update seconds with smaller text
        val secondsFormat = SimpleDateFormat("ss", Locale.getDefault())
        binding.textSeconds.text = secondsFormat.format(calendar.time)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(timeUpdater)
        _binding = null
    }
}