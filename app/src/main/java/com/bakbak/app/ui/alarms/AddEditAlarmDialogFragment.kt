package com.bakbak.app.ui.alarms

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
import com.bakbak.app.data.entity.Alarm
import com.bakbak.app.data.entity.SoundType
import com.bakbak.app.databinding.DialogAddAlarmBinding
import com.google.android.material.chip.Chip
import java.io.File
import java.io.IOException

class AddEditAlarmDialogFragment : DialogFragment() {

    private var _binding: DialogAddAlarmBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AlarmsViewModel by viewModels({ requireParentFragment() })

    private var alarmToEdit: Alarm? = null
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
            alarmToEdit = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.getParcelable(ARG_ALARM, Alarm::class.java)
            } else {
                @Suppress("DEPRECATION")
                it.getParcelable(ARG_ALARM)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddAlarmBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        setupClickListeners()
        populateDataIfEditing()
    }

    private fun setupUI() {
        binding.textDialogTitle.text = if (alarmToEdit != null) {
            getString(R.string.edit_alarm)
        } else {
            getString(R.string.add_alarm)
        }
    }

    private fun setupClickListeners() {
        binding.buttonCancel.setOnClickListener {
            dismiss()
        }

        binding.buttonSave.setOnClickListener {
            saveAlarm()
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
        alarmToEdit?.let { alarm ->
            binding.timePicker.hour = alarm.hour
            binding.timePicker.minute = alarm.minute
            binding.editAlarmLabel.setText(alarm.label)
            binding.switchVibrate.isChecked = alarm.vibrate
            binding.switchSnooze.isChecked = alarm.snoozeEnabled

            selectedSoundUri = alarm.soundUri
            selectedSoundType = alarm.soundType

            when (alarm.soundType) {
                SoundType.DEFAULT -> binding.textSelectedSound.text = getString(R.string.default_sound)
                SoundType.RECORDED -> binding.textSelectedSound.text = "Recorded sound"
                SoundType.FROM_GALLERY -> binding.textSelectedSound.text = "Custom sound"
            }

            // Set repeat days
            val days = alarm.repeatDays.split(",")
            days.forEach { day ->
                when (day) {
                    "SUN" -> binding.chipSunday.isChecked = true
                    "MON" -> binding.chipMonday.isChecked = true
                    "TUE" -> binding.chipTuesday.isChecked = true
                    "WED" -> binding.chipWednesday.isChecked = true
                    "THU" -> binding.chipThursday.isChecked = true
                    "FRI" -> binding.chipFriday.isChecked = true
                    "SAT" -> binding.chipSaturday.isChecked = true
                }
            }
        }
    }

    private fun saveAlarm() {
        val hour = binding.timePicker.hour
        val minute = binding.timePicker.minute
        val label = binding.editAlarmLabel.text.toString()
        val vibrate = binding.switchVibrate.isChecked
        val snoozeEnabled = binding.switchSnooze.isChecked

        // Get selected days
        val selectedDays = mutableListOf<String>()
        if (binding.chipSunday.isChecked) selectedDays.add("SUN")
        if (binding.chipMonday.isChecked) selectedDays.add("MON")
        if (binding.chipTuesday.isChecked) selectedDays.add("TUE")
        if (binding.chipWednesday.isChecked) selectedDays.add("WED")
        if (binding.chipThursday.isChecked) selectedDays.add("THU")
        if (binding.chipFriday.isChecked) selectedDays.add("FRI")
        if (binding.chipSaturday.isChecked) selectedDays.add("SAT")

        val alarm = Alarm(
            id = alarmToEdit?.id ?: 0,
            hour = hour,
            minute = minute,
            label = label,
            isEnabled = alarmToEdit?.isEnabled ?: true,
            repeatDays = selectedDays.joinToString(","),
            soundUri = selectedSoundUri,
            soundType = selectedSoundType,
            vibrate = vibrate,
            snoozeEnabled = snoozeEnabled
        )

        if (alarmToEdit != null) {
            viewModel.updateAlarm(alarm)
        } else {
            viewModel.insertAlarm(alarm)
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
            val outputFile = File.createTempFile("alarm_sound_", ".3gp", outputDir)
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
        private const val ARG_ALARM = "alarm"

        fun newInstance(alarm: Alarm? = null): AddEditAlarmDialogFragment {
            return AddEditAlarmDialogFragment().apply {
                arguments = Bundle().apply {
                    alarm?.let { putParcelable(ARG_ALARM, it) }
                }
            }
        }
    }
}

