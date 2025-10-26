package com.bakbak.app.ui.timers

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.bakbak.app.R
import com.bakbak.app.data.entity.SoundType
import com.bakbak.app.data.entity.Timer
import com.bakbak.app.databinding.DialogAddTimerBinding
import java.io.File
import java.io.IOException

class AddEditTimerDialogFragment : DialogFragment() {

    private var _binding: DialogAddTimerBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: TimersViewModel by viewModels({ requireParentFragment() })
    
    private var timerToEdit: Timer? = null
    private var selectedSoundUri: String? = null
    private var selectedSoundType: SoundType = SoundType.DEFAULT
    
    private var mediaRecorder: MediaRecorder? = null
    private var mediaPlayer: MediaPlayer? = null
    private var isRecording = false
    private var recordingFilePath: String? = null
    
    private val requestAudioPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            startRecording()
        } else {
            Toast.makeText(requireContext(), R.string.audio_permission_required, Toast.LENGTH_SHORT).show()
        }
    }
    
    private val pickAudioLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                selectedSoundUri = uri.toString()
                selectedSoundType = SoundType.FROM_GALLERY
                binding.textSelectedSound.text = "Custom sound selected"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.Theme_BakBak)
        
        arguments?.let {
            timerToEdit = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.getParcelable(ARG_TIMER, Timer::class.java)
            } else {
                @Suppress("DEPRECATION")
                it.getParcelable(ARG_TIMER)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddTimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        setupClickListeners()
        setupNumberPickers()
        populateDataIfEditing()
    }
    
    private fun setupUI() {
        binding.textDialogTitle.text = if (timerToEdit != null) {
            getString(R.string.edit_timer)
        } else {
            getString(R.string.add_timer)
        }
    }
    
    private fun setupNumberPickers() {
        binding.pickerHours.apply {
            minValue = 0
            maxValue = 23
            value = 0
        }
        
        binding.pickerMinutes.apply {
            minValue = 0
            maxValue = 59
            value = 0
        }
        
        binding.pickerSeconds.apply {
            minValue = 0
            maxValue = 59
            value = 0
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonCancel.setOnClickListener {
            dismiss()
        }
        
        binding.buttonSave.setOnClickListener {
            saveTimer()
        }
        
        binding.buttonDefaultSound.setOnClickListener {
            selectedSoundUri = null
            selectedSoundType = SoundType.DEFAULT
            binding.textSelectedSound.text = getString(R.string.default_sound)
        }
        
        binding.buttonRecordSound.setOnClickListener {
            if (isRecording) {
                stopRecording()
            } else {
                checkAudioPermissionAndRecord()
            }
        }
        
        binding.buttonPickSound.setOnClickListener {
            pickSoundFromGallery()
        }
    }
    
    private fun populateDataIfEditing() {
        timerToEdit?.let { timer ->
            binding.editTimerLabel.setText(timer.label)
            binding.pickerHours.value = timer.hours
            binding.pickerMinutes.value = timer.minutes
            binding.pickerSeconds.value = timer.seconds
            binding.switchVibrate.isChecked = timer.vibrate
            
            selectedSoundUri = timer.soundUri
            selectedSoundType = timer.soundType
            
            when (timer.soundType) {
                SoundType.DEFAULT -> binding.textSelectedSound.text = getString(R.string.default_sound)
                SoundType.RECORDED -> binding.textSelectedSound.text = "Recorded sound"
                SoundType.FROM_GALLERY -> binding.textSelectedSound.text = "Custom sound"
            }
        }
    }
    
    private fun saveTimer() {
        val hours = binding.pickerHours.value
        val minutes = binding.pickerMinutes.value
        val seconds = binding.pickerSeconds.value
        val label = binding.editTimerLabel.text.toString()
        val vibrate = binding.switchVibrate.isChecked
        
        // Validate duration
        if (hours == 0 && minutes == 0 && seconds == 0) {
            Toast.makeText(requireContext(), "Please set a valid duration", Toast.LENGTH_SHORT).show()
            return
        }
        
        val totalDurationMs = (hours * 3600L + minutes * 60L + seconds) * 1000L
        
        val timer = Timer(
            id = timerToEdit?.id ?: 0,
            label = label,
            hours = hours,
            minutes = minutes,
            seconds = seconds,
            totalDurationMs = totalDurationMs,
            remainingMs = timerToEdit?.remainingMs ?: totalDurationMs,
            isRunning = timerToEdit?.isRunning ?: false,
            isPaused = timerToEdit?.isPaused ?: false,
            soundUri = selectedSoundUri,
            soundType = selectedSoundType,
            vibrate = vibrate
        )
        
        if (timerToEdit != null) {
            viewModel.updateTimer(timer)
        } else {
            viewModel.insertTimer(timer)
        }
        
        dismiss()
    }
    
    private fun checkAudioPermissionAndRecord() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED -> {
                startRecording()
            }
            else -> {
                requestAudioPermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }
    
    private fun startRecording() {
        try {
            val outputDir = requireContext().getExternalFilesDir(null)
            val outputFile = File.createTempFile("timer_sound_", ".3gp", outputDir)
            recordingFilePath = outputFile.absolutePath
            
            mediaRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(requireContext())
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                setOutputFile(recordingFilePath)

                prepare()
                start()
            }

            isRecording = true
            binding.buttonRecordSound.text = getString(R.string.stop_recording)
            Toast.makeText(requireContext(), R.string.recording, Toast.LENGTH_SHORT).show()

        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(requireContext(), R.string.recording_failed, Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopRecording() {
        try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            isRecording = false
            binding.buttonRecordSound.text = getString(R.string.record_sound)

            recordingFilePath?.let {
                selectedSoundUri = Uri.fromFile(File(it)).toString()
                selectedSoundType = SoundType.RECORDED
                binding.textSelectedSound.text = "Recorded sound"
                Toast.makeText(requireContext(), R.string.recording_saved, Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), R.string.recording_failed, Toast.LENGTH_SHORT).show()
        }
    }

    private fun pickSoundFromGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI)
        pickAudioLauncher.launch(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaRecorder?.release()
        mediaRecorder = null
        mediaPlayer?.release()
        mediaPlayer = null
        _binding = null
    }

    companion object {
        private const val ARG_TIMER = "timer"

        fun newInstance(timer: Timer? = null): AddEditTimerDialogFragment {
            return AddEditTimerDialogFragment().apply {
                arguments = Bundle().apply {
                    timer?.let { putParcelable(ARG_TIMER, it) }
                }
            }
        }
    }
}

