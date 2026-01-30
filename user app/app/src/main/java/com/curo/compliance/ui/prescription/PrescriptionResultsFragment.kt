package com.curo.compliance.ui.prescription

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.curo.compliance.data.model.PrescriptionAnalysis
import com.curo.compliance.databinding.FragmentPrescriptionResultsBinding
import com.google.gson.Gson

class PrescriptionResultsFragment : Fragment() {

    private var _binding: FragmentPrescriptionResultsBinding? = null
    private val binding get() = _binding!!
    private lateinit var analysis: PrescriptionAnalysis

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrescriptionResultsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get analysis data from arguments
        val analysisJson = arguments?.getString("analysis_json")
        if (analysisJson != null) {
            analysis = Gson().fromJson(analysisJson, PrescriptionAnalysis::class.java)
            displayResults()
        }

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnSaveToProfile.setOnClickListener {
            // TODO: Save medicines to user profile
            findNavController().navigateUp()
        }
    }

    private fun displayResults() {
        // Display SOP overview
        binding.tvSopTitle.text = analysis.sop.title
        binding.tvSopOverview.text = analysis.sop.overview

        // Display medicines
        val medicinesAdapter = MedicineListAdapter(analysis.medicines)
        binding.rvMedicines.layoutManager = LinearLayoutManager(context)
        binding.rvMedicines.adapter = medicinesAdapter

        // Display schedule
        val scheduleAdapter = SOPScheduleAdapter(analysis.sop.schedule)
        binding.rvSchedule.layoutManager = LinearLayoutManager(context)
        binding.rvSchedule.adapter = scheduleAdapter

        // Display precautions
        binding.tvPrecautions.text = analysis.sop.precautions.joinToString("\n") { "• $it" }

        // Display warnings
        if (analysis.sop.warnings.isNotEmpty()) {
            binding.tvWarnings.text = analysis.sop.warnings.joinToString("\n") { "• $it" }
            binding.tvWarnings.visibility = View.VISIBLE
            binding.tvWarningsLabel.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
