package com.bakbak.app.ui.alarms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bakbak.app.databinding.FragmentAlarmsBinding
import com.bakbak.app.ui.alarms.adapter.AlarmAdapter

class AlarmsFragment : Fragment() {

    private var _binding: FragmentAlarmsBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AlarmsViewModel by viewModels()
    private lateinit var alarmAdapter: AlarmAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAlarmsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupRecyclerView() {
        alarmAdapter = AlarmAdapter(
            onAlarmToggle = { alarm, isEnabled ->
                viewModel.toggleAlarm(alarm, isEnabled)
            },
            onAlarmEdit = { alarm ->
                val dialog = AddEditAlarmDialogFragment.newInstance(alarm)
                dialog.show(childFragmentManager, "EditAlarmDialog")
            },
            onAlarmDelete = { alarm ->
                viewModel.deleteAlarm(alarm)
            }
        )
        
        binding.recyclerViewAlarms.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = alarmAdapter
        }
    }
    
    private fun setupObservers() {
        viewModel.alarms.observe(viewLifecycleOwner) { alarms ->
            alarmAdapter.submitList(alarms)
            binding.textNoAlarms.visibility = if (alarms.isEmpty()) View.VISIBLE else View.GONE
        }
    }
    
    private fun setupClickListeners() {
        binding.fabAddAlarm.setOnClickListener {
            val dialog = AddEditAlarmDialogFragment.newInstance()
            dialog.show(childFragmentManager, "AddAlarmDialog")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}