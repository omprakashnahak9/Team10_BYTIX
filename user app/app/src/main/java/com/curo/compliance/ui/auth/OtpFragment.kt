package com.curo.compliance.ui.auth

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.databinding.FragmentOtpBinding

class OtpFragment : Fragment() {

    private var _binding: FragmentOtpBinding? = null
    private val binding get() = _binding!!
    private var phoneNumber: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOtpBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get phone number from arguments
        phoneNumber = arguments?.getString("phoneNumber") ?: ""
        val maskedNumber = if (phoneNumber.length >= 10) {
            phoneNumber.substring(0, 5) + "***"
        } else {
            phoneNumber
        }
        
        binding.tvSubtitle.text = "Enter code that we have sent to your number $maskedNumber"
        binding.tvResend.text = "Didn't receive the code?"

        // Setup OTP input auto-focus
        setupOtpInputs()

        // Back button
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Verify button
        binding.btnVerify.setOnClickListener {
            val otp = "${binding.otp1.text}${binding.otp2.text}${binding.otp3.text}${binding.otp4.text}"
            
            if (otp.length == 4) {
                // Check if user is new or existing
                val sharedPreferences = requireActivity().getSharedPreferences("CuraPrefs", android.content.Context.MODE_PRIVATE)
                val isNewUser = sharedPreferences.getBoolean("isNewUser_$phoneNumber", true)

                if (isNewUser) {
                    // New user - navigate to user details screen
                    Toast.makeText(context, "Verification successful! Please complete your profile", Toast.LENGTH_SHORT).show()
                    val bundle = Bundle()
                    bundle.putString("phoneNumber", phoneNumber)
                    findNavController().navigate(R.id.action_otp_to_userDetails, bundle)
                } else {
                    // Existing user - save login status and navigate to home
                    sharedPreferences.edit().apply {
                        putBoolean("isLoggedIn", true)
                        putString("userMobile", phoneNumber)
                        apply()
                    }

                    Toast.makeText(context, "Welcome back!", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_otp_to_home)
                }
            } else {
                Toast.makeText(context, "Please enter complete OTP", Toast.LENGTH_SHORT).show()
            }
        }

        // Resend button
        binding.btnResend.setOnClickListener {
            Toast.makeText(context, "OTP resent!", Toast.LENGTH_SHORT).show()
            // Clear OTP fields
            binding.otp1.text.clear()
            binding.otp2.text.clear()
            binding.otp3.text.clear()
            binding.otp4.text.clear()
            binding.otp1.requestFocus()
        }
    }

    private fun setupOtpInputs() {
        val otpFields = listOf(binding.otp1, binding.otp2, binding.otp3, binding.otp4)

        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    }
                }

                override fun afterTextChanged(s: Editable?) {}
            })

            editText.setOnKeyListener { _, keyCode, event ->
                if (keyCode == android.view.KeyEvent.KEYCODE_DEL && editText.text.isEmpty() && index > 0) {
                    otpFields[index - 1].requestFocus()
                    true
                } else {
                    false
                }
            }
        }

        // Focus on first field
        binding.otp1.requestFocus()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
