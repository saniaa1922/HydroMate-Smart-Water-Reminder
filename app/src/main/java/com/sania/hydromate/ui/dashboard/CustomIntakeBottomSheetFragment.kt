package com.sania.hydromate.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.R
import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.databinding.DialogCustomIntakeBinding
import com.sania.hydromate.viewmodel.DashboardViewModel

class CustomIntakeBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: DialogCustomIntakeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    private var selectedBeverage: BeverageType = BeverageType.WATER

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogCustomIntakeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
    }

    private fun setupListeners() {
        binding.ivCloseDialog.setOnClickListener { dismiss() }
        binding.btnCancelIntake.setOnClickListener { dismiss() }

        // Preset Chips
        binding.chip150.setOnClickListener { binding.etCustomAmount.setText("150") }
        binding.chip330.setOnClickListener { binding.etCustomAmount.setText("330") }
        binding.chip400.setOnClickListener { binding.etCustomAmount.setText("400") }
        binding.chip600.setOnClickListener { binding.etCustomAmount.setText("600") }

        // Beverage Type Selection
        binding.cgBeverageType.setOnCheckedStateChangeListener { _, checkedIds ->
            selectedBeverage = when {
                checkedIds.contains(R.id.chipWater) -> BeverageType.WATER
                checkedIds.contains(R.id.chipCoffee) -> BeverageType.COFFEE
                checkedIds.contains(R.id.chipTea) -> BeverageType.TEA
                checkedIds.contains(R.id.chipJuice) -> BeverageType.JUICE
                else -> BeverageType.WATER
            }
        }

        // Add Intake Action
        binding.btnAddCustomIntake.setOnClickListener {
            val amount = binding.etCustomAmount.text.toString().toIntOrNull()
            if (amount != null && amount > 0) {
                viewModel.logWater(amount, selectedBeverage)
                Toast.makeText(requireContext(), "Added $amount ml ${selectedBeverage.displayName}!", Toast.LENGTH_SHORT).show()
                dismiss()
            } else {
                Toast.makeText(requireContext(), "Please enter a valid amount", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
