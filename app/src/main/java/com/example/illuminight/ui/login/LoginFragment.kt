package com.example.illuminight.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.illuminight.R
import com.example.illuminight.ServiceLocator
import com.example.illuminight.databinding.FragmentLoginBinding
import com.example.illuminight.presenter.login.LoginContract
import com.example.illuminight.presenter.login.LoginPresenter
import com.google.android.material.snackbar.Snackbar

class LoginFragment : Fragment(), LoginContract.View {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val presenter by lazy { LoginPresenter(ServiceLocator.authRepository) }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter.attach(this)

        binding.btnLogin.setOnClickListener {
            presenter.onLoginClicked(
                binding.etEmail.text?.toString().orEmpty(),
                binding.etPassword.text?.toString().orEmpty()
            )
        }
        binding.tvGoRegister.setOnClickListener { presenter.onRegisterLinkClicked() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }

    // View implementations
    override fun showEmailError(message: String?) { binding.tilEmail.error = message }
    override fun showPasswordError(message: String?) { binding.tilPassword.error = message }
    override fun showLoading(show: Boolean) { binding.progress.visibility = if (show) View.VISIBLE else View.GONE }
    override fun showGeneralError(message: String) { Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show() }
    override fun navigateToHome() { findNavController().navigate(R.id.action_loginFragment_to_homeFragment) }
    override fun navigateToRegister() { findNavController().navigate(R.id.action_loginFragment_to_registerFragment) }
}
