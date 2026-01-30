package com.curo.compliance.ui.caregiver

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.curo.compliance.databinding.FragmentSopSelectionBinding

class SopSelectionFragment : Fragment() {

    private var _binding: FragmentSopSelectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSopSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.cardManualEntry.setOnClickListener {
            showEditor("")
        }

        binding.cardUploadPrescription.setOnClickListener {
            startMockAnalysis()
        }

        binding.btnSaveSop.setOnClickListener {
            val sop = binding.etSopContent.text.toString()
            if (sop.isNotEmpty()) {
                // Return result to previous fragment
                val result = Bundle().apply {
                    putString("selected_sop", sop)
                }
                parentFragmentManager.setFragmentResult("sop_request", result)
                findNavController().navigateUp()
            }
        }
    }

    private fun showEditor(initialContent: String) {
        binding.layoutAiAnalysis.visibility = View.GONE
        binding.textSopEditorLabel.visibility = View.VISIBLE
        binding.etSopContent.visibility = View.VISIBLE
        binding.btnSaveSop.visibility = View.VISIBLE
        binding.etSopContent.setText(initialContent)
    }

    private fun startMockAnalysis() {
        binding.textSopEditorLabel.visibility = View.GONE
        binding.etSopContent.visibility = View.GONE
        binding.btnSaveSop.visibility = View.GONE
        binding.layoutAiAnalysis.visibility = View.VISIBLE

        // Simulate AI analysis delay
        Handler(Looper.getMainLooper()).postDelayed({
            if (_binding != null) {
                val mockSop = "Standard Operating Procedure:\n\n" +
                        "1. Patient Monitoring: Check vital signs every 4 hours.\n" +
                        "2. Medication Admin: 500mg Paracetamol after lunch.\n" +
                        "3. Wound Care: Clean bandage twice daily.\n" +
                        "4. Mobility: Assist with 10-minute walks."
                showEditor(mockSop)
            }
        }, 3000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
