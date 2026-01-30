package com.curo.compliance.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.databinding.FragmentUserDetailsBinding

class UserDetailsFragment : Fragment() {

    private var _binding: FragmentUserDetailsBinding? = null
    private val binding get() = _binding!!
    private var phoneNumber: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get phone number from arguments
        phoneNumber = arguments?.getString("phoneNumber") ?: ""

        binding.btnContinue.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()
            val age = binding.etAge.text.toString()
            
            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val gender = when (selectedGenderId) {
                R.id.rb_male -> "Male"
                R.id.rb_female -> "Female"
                R.id.rb_other -> "Other"
                else -> ""
            }

            // Validate inputs
            if (name.isEmpty()) {
                Toast.makeText(context, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(context, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (age.isEmpty()) {
                Toast.makeText(context, "Please enter your age", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (gender.isEmpty()) {
                Toast.makeText(context, "Please select your gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save user details
            val sharedPreferences = requireActivity().getSharedPreferences("CuraPrefs", android.content.Context.MODE_PRIVATE)
            sharedPreferences.edit().apply {
                putBoolean("isLoggedIn", true)
                putString("userMobile", phoneNumber)
                putString("userName", name)
                putString("userEmail", email)
                putString("userAge", age)
                putString("userGender", gender)
                putBoolean("isNewUser_$phoneNumber", false)
                apply()
            }

            Toast.makeText(context, "Profile completed successfully!", Toast.LENGTH_SHORT).show()

            // Navigate to home
            findNavController().navigate(R.id.action_userDetails_to_home)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
