package com.curo.compliance.ui.caregiver

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.curo.compliance.databinding.FragmentAppointmentBinding

class AppointmentFragment : Fragment() {

    private var _binding: FragmentAppointmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAppointmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnAddSop.setOnClickListener {
            findNavController().navigate(com.curo.compliance.R.id.action_appointment_to_sop)
        }

        // Handle SOP selection result
        parentFragmentManager.setFragmentResultListener("sop_request", viewLifecycleOwner) { _, bundle ->
            val selectedSop = bundle.getString("selected_sop")
            if (selectedSop != null) {
                updateSopSelectedState(selectedSop)
            }
        }

        binding.btnBooking.setOnClickListener {
            // Future: Handle booking logic
        }
    }

    private fun updateSopSelectedState(sop: String) {
        binding.tvSopTitle.text = "SOP Selected"
        binding.tvSopSubtitle.text = if (sop.length > 50) sop.take(50) + "..." else sop
        binding.ivSopIcon.setImageResource(com.curo.compliance.R.drawable.ic_status_completed)
        binding.ivSopIcon.imageTintList = android.content.res.ColorStateList.valueOf(
            androidx.core.content.ContextCompat.getColor(requireContext(), com.curo.compliance.R.color.medicine_badge_discount)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
