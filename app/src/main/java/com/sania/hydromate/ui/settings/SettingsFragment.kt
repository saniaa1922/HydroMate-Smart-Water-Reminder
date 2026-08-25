package com.sania.hydromate.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.R
import com.sania.hydromate.databinding.FragmentSettingsBinding
import com.sania.hydromate.ui.onboarding.OnboardingActivity
import com.sania.hydromate.viewmodel.SettingsViewModel
import com.sania.hydromate.worker.ReminderScheduler

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SettingsViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    private val intervalOptions = listOf(30, 60, 90, 120)
    private val intervalLabels = listOf("30 Minutes", "1 Hour", "1.5 Hours", "2 Hours")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinner()
        setupListeners()
        observeViewModel()
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            intervalLabels
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerInterval.adapter = adapter
    }

    private fun setupListeners() {
        // Edit Profile
        binding.btnEditProfile.setOnClickListener {
            findNavController().navigate(R.id.action_settings_to_edit_profile)
        }

        // Notification toggle
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setNotificationsEnabled(isChecked)
            if (isChecked) {
                val interval = intervalOptions[binding.spinnerInterval.selectedItemPosition]
                ReminderScheduler.scheduleWorkManagerReminders(requireContext(), interval)
                ReminderScheduler.scheduleExactAlarm(requireContext(), interval)
                Snackbar.make(binding.root, "Reminders enabled!", Snackbar.LENGTH_SHORT).show()
            } else {
                ReminderScheduler.cancelWorkManagerReminders(requireContext())
                ReminderScheduler.cancelExactAlarm(requireContext())
                Snackbar.make(binding.root, "Reminders disabled", Snackbar.LENGTH_SHORT).show()
            }
        }

        // Reminder Interval spinner
        binding.spinnerInterval.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val interval = intervalOptions[position]
                viewModel.setReminderInterval(interval)
                if (binding.switchNotifications.isChecked) {
                    ReminderScheduler.scheduleWorkManagerReminders(requireContext(), interval)
                    ReminderScheduler.scheduleExactAlarm(requireContext(), interval)
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // Dark mode toggle
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setDarkMode(isChecked)
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Reset All Data
        binding.btnResetAllData.setOnClickListener {
            showResetConfirmationDialog()
        }
    }

    private fun observeViewModel() {
        viewModel.user.observe(viewLifecycleOwner) { user ->
            if (user != null) {
                binding.tvProfileNameGoal.text = "${user.name} • ${user.dailyGoalMl} ml / day"
                binding.tvProfileSubtext.text = "Weight: ${user.weightKg} kg"
            }
        }

        viewModel.notificationsEnabled.observe(viewLifecycleOwner) { enabled ->
            binding.switchNotifications.isChecked = enabled
        }

        viewModel.reminderInterval.observe(viewLifecycleOwner) { minutes ->
            val index = intervalOptions.indexOf(minutes)
            if (index >= 0) {
                binding.spinnerInterval.setSelection(index)
            }
        }

        viewModel.isDarkMode.observe(viewLifecycleOwner) { isDark ->
            binding.switchDarkMode.isChecked = isDark
        }
    }

    private fun showResetConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.reset_confirm_title)
            .setMessage(R.string.reset_confirm_message)
            .setPositiveButton(R.string.reset) { _, _ ->
                viewModel.resetAllData {
                    val intent = Intent(requireContext(), OnboardingActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                    requireActivity().finish()
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
