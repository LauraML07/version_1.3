package com.example.versin12.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.versin12.R
import com.example.versin12.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    fun filtrarCafeterias(categoria: String) {
        val fragment = childFragmentManager
            .findFragmentById(R.id.fragmentContainerCafeterias) as? CafeteriasFragment
        fragment?.filtrarCategoria(categoria)
    }
}