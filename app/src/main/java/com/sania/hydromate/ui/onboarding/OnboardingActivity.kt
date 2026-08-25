package com.sania.hydromate.ui.onboarding

import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.databinding.ActivityOnboardingBinding
import com.sania.hydromate.ui.MainActivity
import com.sania.hydromate.viewmodel.OnboardingViewModel
import java.util.Calendar
import java.util.Locale

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private val viewModel: OnboardingViewModel by viewModels {
        (application as HydroMateApp).viewModelFactory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        // Weight change listener
        binding.etWeight.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val weight = s?.toString()?.toFloatOrNull() ?: 70f
                viewModel.onWeightChanged(weight)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Time pickers
        binding.etWakeup.setOnClickListener {
            showTimePicker { formattedTime ->
                binding.etWakeup.setText(formattedTime)
            }
        }

        binding.etSleep.setOnClickListener {
            showTimePicker { formattedTime ->
                binding.etSleep.setText(formattedTime)
            }
        }

        // Get Started Action
        binding.btnGetStarted.setOnClickListener {
            val name = binding.etName.text?.toString() ?: "Alex"
            val weight = binding.etWeight.text?.toString()?.toFloatOrNull() ?: 70f
            val wakeup = binding.etWakeup.text?.toString() ?: "07:00"
            val sleep = binding.etSleep.text?.toString() ?: "23:00"

            viewModel.completeOnboarding(name, weight, wakeup, sleep) {
                val intent = Intent(this, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                finish()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.suggestedGoal.observe(this) { goalMl ->
            val liters = goalMl / 1000f
            binding.tvCalculatedGoal.text = String.format(Locale.getDefault(), "%.1f L", liters)
        }
    }

    private fun showTimePicker(onTimeSelected: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        TimePickerDialog(this, { _, selectedHour, selectedMinute ->
            val formatted = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute)
            onTimeSelected(formatted)
        }, hour, minute, true).show()
    }
}
