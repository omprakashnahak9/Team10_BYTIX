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
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.data.repository.AuthRepository
import com.curo.compliance.databinding.FragmentOtpBinding
import com.curo.compliance.utils.PreferenceManager
import kotlinx.coroutines.launch

class OtpFragment : Fragment() {

    private var _binding: FragmentOtpBinding? = null
    private val binding get() = _binding!!
    private var phoneNumber: String = ""
    private val authRepository = AuthRepository()
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOtpBinding.inflate(inflater, container, false)
        preferenceManager = PreferenceManager(requireContext())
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
            val otp = "${binding.otp1.text}${binding.otp2.text}${binding.otp3.text}${binding.otp4.text}${binding.otp5.text}${binding.otp6.text}"
            
            if (otp.length == 6) {
                verifyOTP(otp)
            } else {
                Toast.makeText(context, "Please enter complete 6-digit OTP", Toast.LENGTH_SHORT).show()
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
            binding.otp5.text.clear()
            binding.otp6.text.clear()
            binding.otp1.requestFocus()
        }
    }

    private fun setupOtpInputs() {
        val otpFields = listOf(binding.otp1, binding.otp2, binding.otp3, binding.otp4, binding.otp5, binding.otp6)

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

    private fun verifyOTP(otp: String) {
        // Show loading
        binding.btnVerify.isEnabled = false
        binding.btnVerify.text = "Verifying..."
        
        lifecycleScope.launch {
            val result = authRepository.verifyOTP(phoneNumber, otp)
            
            result.onSuccess { authResponse ->
                // Save auth data
                preferenceManager.saveAuthData(
                    authResponse.accessToken,
                    authResponse.userId,
                    phoneNumber
                )
                
                if (authResponse.isNewUser) {
                    // New user - navigate to user details screen
                    Toast.makeText(context, "Verification successful! Please complete your profile", Toast.LENGTH_SHORT).show()
                    val bundle = Bundle()
                    bundle.putString("phoneNumber", phoneNumber)
                    bundle.putString("userId", authResponse.userId)
                    findNavController().navigate(R.id.action_otp_to_userDetails, bundle)
                } else {
                    // Existing user - navigate to home
                    Toast.makeText(context, "Welcome back!", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_otp_to_home)
                }
            }
            
            result.onFailure { error ->
                Toast.makeText(
                    context,
                    "Invalid OTP: ${error.message}",
                    Toast.LENGTH_SHORT
                ).show()
                
                // Reset button
                binding.btnVerify.isEnabled = true
                binding.btnVerify.text = "Verify"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
