package com.example.versin12.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.versin12.ui.adapters.AdapterCategoria
import com.example.versin12.ui.activities.MainActivity
import com.example.versin12.data.Repository
import com.example.versin12.databinding.FragmentCategoriasBinding

class CategoriasFragment : Fragment() {

    private lateinit var binding: FragmentCategoriasBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoriasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvCategorias.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val adapter = AdapterCategoria(Repository.listCategorias) { categoriaSeleccionada ->
            (activity as? MainActivity)?.filtrarCafeterias(categoriaSeleccionada)
        }
        binding.rvCategorias.adapter = adapter
    }
}