package com.example.illuminight.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.illuminight.R
import com.example.illuminight.ServiceLocator
import com.example.illuminight.databinding.FragmentHomeBinding
import com.example.illuminight.presenter.home.HomeContract
import com.example.illuminight.presenter.home.HomePresenter
import com.google.android.material.snackbar.Snackbar

class HomeFragment : Fragment(), HomeContract.View {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val presenter by lazy { HomePresenter(ServiceLocator.authRepository) }
    private val adapter = HomeItemAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter.attach(this)
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        binding.btnLogout.setOnClickListener { presenter.onLogout() }
        
        // Temporary debug button - remove after testing
        binding.btnLogout.setOnLongClickListener {
            ServiceLocator.authRepository.clearAllUsers()
            showMessage("All users cleared!")
            true
        }
        
        presenter.load()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }

    // View impl
    override fun showWelcome(name: String) { binding.tvWelcome.text = "Welcome, $name" }
    override fun showItems(items: List<String>) { adapter.submit(items) }
    override fun showMessage(message: String) { Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show() }
    override fun goToLogin() { findNavController().navigate(R.id.action_homeFragment_to_loginFragment) }

    override fun showBulbState(on: Boolean) {
        binding.imgBulb.setImageResource(
            if (on) R.drawable.ic_bulb_on else R.drawable.ic_bulb_off
        )
    }
}
