package com.sania.hydromate.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.R
import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.databinding.FragmentDashboardBinding
import com.sania.hydromate.viewmodel.DashboardViewModel

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        // Quick 100ml
        binding.cardQuick100.setOnClickListener {
            viewModel.logWater(100, BeverageType.WATER)
            showLogSnackbar(100)
        }

        // Quick 250ml
        binding.cardQuick250.setOnClickListener {
            viewModel.logWater(250, BeverageType.WATER)
            showLogSnackbar(250)
        }

        // Quick 500ml
        binding.cardQuick500.setOnClickListener {
            viewModel.logWater(500, BeverageType.WATER)
            showLogSnackbar(500)
        }

        // Custom Card Click
        binding.cardCustom.setOnClickListener {
            openCustomIntakeDialog()
        }

        // FAB Click
        binding.fabAddWater.setOnClickListener {
            openCustomIntakeDialog()
        }
    }

    private fun openCustomIntakeDialog() {
        findNavController().navigate(R.id.action_dashboard_to_custom_intake)
    }

    private fun showLogSnackbar(amount: Int) {
        Snackbar.make(binding.root, "Logged +$amount ml water! 💧", Snackbar.LENGTH_SHORT)
            .setAnchorView(binding.fabAddWater)
            .show()
    }

    private fun observeViewModel() {
        viewModel.todayTotal.observe(viewLifecycleOwner) { totalMl ->
            val consumed = totalMl ?: 0
            val goal = viewModel.dailyGoal
            binding.circularProgressView.setProgress(consumed, goal, animate = true)
        }

        viewModel.currentStreak.observe(viewLifecycleOwner) { streak ->
            binding.tvStreakBadge.text = getString(R.string.current_streak, streak)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshStreak()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
