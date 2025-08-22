package com.example.illuminight.ui.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.illuminight.R
import com.example.illuminight.ServiceLocator
import com.example.illuminight.databinding.FragmentRegisterBinding
import com.example.illuminight.presenter.register.RegisterContract
import com.example.illuminight.presenter.register.RegisterPresenter
import com.google.android.material.snackbar.Snackbar

class RegisterFragment : Fragment(), RegisterContract.View {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val presenter by lazy { RegisterPresenter(ServiceLocator.authRepository) }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter.attach(this)

        binding.ivBackArrow.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnRegister.setOnClickListener {
            val firstName = binding.etFirstName.text?.toString().orEmpty()
            val lastName = binding.etLastName.text?.toString().orEmpty()
            val fullName = "$firstName $lastName".trim()
            
            presenter.onRegisterClicked(
                fullName,
                binding.etEmail.text?.toString().orEmpty(),
                binding.etPassword.text?.toString().orEmpty(),
                binding.etConfirmPassword.text?.toString().orEmpty()
            )
        }

        binding.tvGoLogin.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }

    // View impl
    override fun showNameError(message: String?) { 
        binding.tilFirstName.error = message 
        binding.tilLastName.error = message
    }
    override fun showEmailError(message: String?) { binding.tilEmail.error = message }
    override fun showPasswordError(message: String?) { binding.tilPassword.error = message }
    override fun showConfirmError(message: String?) { binding.tilConfirmPassword.error = message }
    override fun showLoading(show: Boolean) { binding.progress.visibility = if (show) View.VISIBLE else View.GONE }
    override fun showGeneralError(message: String) { Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show() }
    override fun showRegisteredAndGoToLogin() {
        Snackbar.make(binding.root, "Registered! Please login.", Snackbar.LENGTH_SHORT).show()
        findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
    }
}
