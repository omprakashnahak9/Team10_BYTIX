package com.curo.compliance.ui.caregiver

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.data.repository.PrescriptionRepository
import com.curo.compliance.databinding.FragmentSopSelectionBinding
import kotlinx.coroutines.launch

class SopSelectionFragment : Fragment() {

    private var _binding: FragmentSopSelectionBinding? = null
    private val binding get() = _binding!!
    private val prescriptionRepository = PrescriptionRepository()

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
            // Navigate to prescription upload screen
            findNavController().navigate(R.id.action_sop_to_prescriptionUpload)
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
        
        // Check if returning from prescription analysis
        parentFragmentManager.setFragmentResultListener("prescription_analysis", viewLifecycleOwner) { _, bundle ->
            val analysisJson = bundle.getString("analysis_json")
            if (analysisJson != null) {
                displayAnalysisResult(analysisJson)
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

    private fun displayAnalysisResult(analysisJson: String) {
        try {
            val analysis = com.google.gson.Gson().fromJson(
                analysisJson,
                com.curo.compliance.data.model.PrescriptionAnalysis::class.java
            )
            
            // Format the SOP from analysis
            val sopText = buildString {
                append("${analysis.sop.title}\n\n")
                append("Overview:\n${analysis.sop.overview}\n\n")
                
                append("Medicines:\n")
                analysis.medicines.forEach { medicine ->
                    append("• ${medicine.name} - ${medicine.dosage}\n")
                    append("  ${medicine.frequency}, ${medicine.timing}\n")
                    append("  Duration: ${medicine.duration}\n")
                    if (!medicine.instructions.isNullOrEmpty()) {
                        append("  ${medicine.instructions}\n")
                    }
                    append("\n")
                }
                
                append("\nDaily Schedule:\n")
                analysis.sop.schedule.forEach { schedule ->
                    append("${schedule.time}:\n")
                    schedule.medicines.forEach { med ->
                        append("  • $med\n")
                    }
                    append("  ${schedule.instructions}\n\n")
                }
                
                append("\nPrecautions:\n")
                analysis.sop.precautions.forEach { precaution ->
                    append("• $precaution\n")
                }
                
                if (analysis.sop.warnings.isNotEmpty()) {
                    append("\n⚠️ Warnings:\n")
                    analysis.sop.warnings.forEach { warning ->
                        append("• $warning\n")
                    }
                }
            }
            
            showEditor(sopText)
            Toast.makeText(context, "SOP generated from prescription", Toast.LENGTH_SHORT).show()
            
        } catch (e: Exception) {
            Toast.makeText(context, "Error processing analysis", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
