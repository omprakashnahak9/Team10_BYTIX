package com.curo.compliance.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.curo.compliance.R
import com.curo.compliance.data.repository.AuthRepository
import com.curo.compliance.databinding.FragmentLoginBinding
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val authRepository = AuthRepository()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val mobile = binding.etMobile.text.toString()
            
            if (mobile.isEmpty() || mobile.length != 10) {
                Toast.makeText(context, "Please enter a valid 10-digit mobile number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sendOTP(mobile)
        }
    }

    private fun sendOTP(mobile: String) {
        // Show loading
        binding.btnLogin.isEnabled = false
        binding.btnLogin.text = "Sending OTP..."
        
        val phoneWithCode = "+91$mobile"
        
        lifecycleScope.launch {
            val result = authRepository.sendOTP(phoneWithCode)
            
            result.onSuccess { response ->
                Toast.makeText(context, "OTP sent to $mobile", Toast.LENGTH_SHORT).show()
                
                // For development, show OTP in toast
                response.otp?.let {
                    Toast.makeText(context, "OTP: $it (Dev Mode)", Toast.LENGTH_LONG).show()
                }
                
                // Navigate to OTP screen
                val bundle = Bundle()
                bundle.putString("phoneNumber", phoneWithCode)
                findNavController().navigate(R.id.action_login_to_otp, bundle)
            }
            
            result.onFailure { error ->
                Toast.makeText(
                    context,
                    "Failed to send OTP: ${error.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
            
            // Reset button
            binding.btnLogin.isEnabled = true
            binding.btnLogin.text = "Continue"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
