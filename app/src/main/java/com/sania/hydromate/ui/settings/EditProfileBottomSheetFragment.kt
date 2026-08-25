package com.sania.hydromate.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.databinding.DialogEditProfileBinding
import com.sania.hydromate.viewmodel.SettingsViewModel

class EditProfileBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: DialogEditProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SettingsViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.user.observe(viewLifecycleOwner) { user ->
            if (user != null) {
                binding.etEditName.setText(user.name)
                binding.etEditWeight.setText(user.weightKg.toString())
                binding.etEditDailyGoal.setText(user.dailyGoalMl.toString())
            }
        }

        binding.btnCancelEditProfile.setOnClickListener { dismiss() }

        binding.btnSaveProfile.setOnClickListener {
            val name = binding.etEditName.text.toString().trim()
            val weight = binding.etEditWeight.text.toString().toFloatOrNull() ?: 70f
            val goal = binding.etEditDailyGoal.text.toString().toIntOrNull() ?: 2500

            if (name.isNotEmpty() && weight > 0 && goal > 0) {
                viewModel.updateProfile(name, weight, goal)
                Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
                dismiss()
            } else {
                Toast.makeText(requireContext(), "Please fill in valid details", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
