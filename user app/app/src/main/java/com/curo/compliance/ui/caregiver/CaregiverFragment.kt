package com.curo.compliance.ui.caregiver

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.curo.compliance.databinding.FragmentCaregiverBinding

class CaregiverFragment : Fragment() {

    private var _binding: FragmentCaregiverBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCaregiverBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val adapter = CaregiverAdapter(listOf("Chirag Sharma", "Ananya Patel", "Vikram Singh", "Priya Desai"))
        binding.recyclerCaregivers.layoutManager = LinearLayoutManager(context)
        binding.recyclerCaregivers.adapter = adapter

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
