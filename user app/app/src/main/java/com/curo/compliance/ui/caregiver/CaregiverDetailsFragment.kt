package com.curo.compliance.ui.caregiver

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.databinding.FragmentCaregiverDetailsBinding

class CaregiverDetailsFragment : Fragment() {

    private var _binding: FragmentCaregiverDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCaregiverDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnBookNow.setOnClickListener {
            findNavController().navigate(R.id.action_details_to_appointment)
        }

        // Tab Switching Logic
        binding.tabAbout.setOnClickListener { switchTab(true) }
        binding.tabReviews.setOnClickListener { switchTab(false) }
    }

    private fun switchTab(isAbout: Boolean) {
        // Update Indicator Position
        val params = binding.tabIndicator.layoutParams as ConstraintLayout.LayoutParams
        params.horizontalBias = if (isAbout) 0.0f else 1.0f
        binding.tabIndicator.layoutParams = params

        // Update Text Styles
        binding.tabAbout.setTextColor(if (isAbout) 0xFF000000.toInt() else 0xFF9E9E9E.toInt())
        binding.tabAbout.setTypeface(null, if (isAbout) android.graphics.Typeface.BOLD else android.graphics.Typeface.NORMAL)

        binding.tabReviews.setTextColor(if (isAbout) 0xFF9E9E9E.toInt() else 0xFF000000.toInt())
        binding.tabReviews.setTypeface(null, if (isAbout) android.graphics.Typeface.NORMAL else android.graphics.Typeface.BOLD)

        // Toggle Content Visibility
        binding.layoutAboutSection.visibility = if (isAbout) View.VISIBLE else View.GONE
        binding.layoutReviewsSection.visibility = if (isAbout) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
