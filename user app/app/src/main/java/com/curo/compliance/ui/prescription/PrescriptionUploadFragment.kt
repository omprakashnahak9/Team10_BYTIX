package com.curo.compliance.ui.prescription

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
import com.curo.compliance.databinding.FragmentPrescriptionUploadBinding
import kotlinx.coroutines.launch

class PrescriptionUploadFragment : Fragment() {

    private var _binding: FragmentPrescriptionUploadBinding? = null
    private val binding get() = _binding!!
    private val prescriptionRepository = PrescriptionRepository()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrescriptionUploadBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnAnalyze.setOnClickListener {
            val medicineText = binding.etMedicineInput.text.toString().trim()
            
            if (medicineText.isEmpty()) {
                Toast.makeText(context, "Please enter medicine information", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            analyzePrescription(medicineText)
        }
    }

    private fun analyzePrescription(medicineText: String) {
        // Show loading
        binding.progressBar.visibility = View.VISIBLE
        binding.btnAnalyze.isEnabled = false
        binding.btnAnalyze.text = "Analyzing..."

        lifecycleScope.launch {
            val result = prescriptionRepository.analyzePrescriptionFromText(medicineText)

            result.onSuccess { analysis ->
                // Hide loading
                binding.progressBar.visibility = View.GONE
                binding.btnAnalyze.isEnabled = true
                binding.btnAnalyze.text = "Analyze Medicines"

                // Return result to SOP selection fragment
                val bundle = Bundle().apply {
                    putString("analysis_json", com.google.gson.Gson().toJson(analysis))
                }
                parentFragmentManager.setFragmentResult("prescription_analysis", bundle)
                
                Toast.makeText(
                    context,
                    "Analysis complete! Returning to SOP editor...",
                    Toast.LENGTH_SHORT
                ).show()
                
                // Navigate back
                findNavController().navigateUp()
            }

            result.onFailure { error ->
                // Hide loading
                binding.progressBar.visibility = View.GONE
                binding.btnAnalyze.isEnabled = true
                binding.btnAnalyze.text = "Analyze Medicines"

                Toast.makeText(
                    context,
                    "Analysis failed: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
