package com.example.versin12.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.versin12.R
import com.example.versin12.databinding.FragmentDetalleCafeteriaBinding

class DetalleCafeteriaFragment : Fragment() {

    private lateinit var binding: FragmentDetalleCafeteriaBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetalleCafeteriaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString("name") ?: ""
        val city = arguments?.getString("city") ?: ""
        val category = arguments?.getString("category") ?: ""
        val phone = arguments?.getString("phone") ?: ""
        val image = arguments?.getString("image") ?: ""

        binding.tvDetalleNombre.text = name
        binding.tvDetalleCategoria.text = category
        binding.tvDetalleCiudad.text = "Ciudad: $city"
        binding.tvDetalleTelefono.text = "Teléfono: $phone"

        Glide.with(requireContext())
            .load(image)
            .placeholder(R.drawable.ic_menu_gallery)
            .error(R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(binding.ivDetalleImagen)

        binding.btnVolverDetalle.setOnClickListener {
            findNavController().navigateUp()
        }
    }
}