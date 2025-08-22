package com.example.illuminight.ui.landing

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
//import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.example.illuminight.R
// import com.example.illuminight.databinding.FragmentLandingBinding

class LandingFragment : Fragment() {
    // private var _binding: FragmentLandingBinding? = null
    // private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        // _binding = FragmentLandingBinding.inflate(inflater, container, false)
        // return binding.root
        return inflater.inflate(R.layout.fragment_landing, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // binding.btnGetStarted.setOnClickListener {
        view.findViewById<View>(R.id.btnGetStarted).setOnClickListener {
            val navHostFragment = requireActivity().supportFragmentManager
                .findFragmentById(R.id.nav_host) as NavHostFragment
            val navController = navHostFragment.navController
            navController.navigate(R.id.action_landingFragment_to_loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // _binding = null
    }
}
