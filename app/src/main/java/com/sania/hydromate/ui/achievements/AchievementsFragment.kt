package com.sania.hydromate.ui.achievements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.databinding.FragmentAchievementsBinding
import com.sania.hydromate.viewmodel.AchievementsViewModel

class AchievementsFragment : Fragment() {

    private var _binding: FragmentAchievementsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AchievementsViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    private lateinit var adapter: AchievementsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAchievementsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = AchievementsAdapter()
        binding.rvAchievements.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvAchievements.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.allAchievements.observe(viewLifecycleOwner) { badges ->
            adapter.submitList(badges)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
