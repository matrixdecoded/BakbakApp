package com.bakbak.app.ui.timers

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bakbak.app.databinding.FragmentTimersBinding
import com.bakbak.app.ui.timers.adapter.TimerAdapter

class TimersFragment : Fragment() {

    private var _binding: FragmentTimersBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: TimersViewModel by viewModels()
    private lateinit var timerAdapter: TimerAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTimersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupRecyclerView() {
        timerAdapter = TimerAdapter(
            onTimerStart = { timer ->
                viewModel.startTimer(timer)
            },
            onTimerPause = { timer ->
                viewModel.pauseTimer(timer)
            },
            onTimerReset = { timer ->
                viewModel.resetTimer(timer)
            },
            onTimerEdit = { timer ->
                val dialog = AddEditTimerDialogFragment.newInstance(timer)
                dialog.show(childFragmentManager, "EditTimerDialog")
            },
            onTimerDelete = { timer ->
                viewModel.deleteTimer(timer)
            }
        )
        
        binding.recyclerViewTimers.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = timerAdapter
        }
    }
    
    private fun setupObservers() {
        viewModel.timers.observe(viewLifecycleOwner) { timers ->
            timerAdapter.submitList(timers)
            binding.textNoTimers.visibility = if (timers.isEmpty()) View.VISIBLE else View.GONE
        }
    }
    
    private fun setupClickListeners() {
        binding.fabAddTimer.setOnClickListener {
            val dialog = AddEditTimerDialogFragment.newInstance()
            dialog.show(childFragmentManager, "AddTimerDialog")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}