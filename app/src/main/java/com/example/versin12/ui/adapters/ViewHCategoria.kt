package com.example.versin12.ui.adapters

import android.graphics.Color
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.versin12.databinding.ItemCategoriaBinding
import com.example.versin12.models.Categoria

class ViewHCategoria(
    view: View,
    val onCategoriaClick: (Int, String) -> Unit
) : RecyclerView.ViewHolder(view) {

    val binding = ItemCategoriaBinding.bind(view)

    fun renderize(categoria: Categoria, position: Int, seleccionada: Boolean) {
        binding.tvNombreCategoria.text = categoria.name
        val colorFondo = if (seleccionada) "#C86D3B" else "#4E342E"
        binding.cardCategoria.setCardBackgroundColor(Color.parseColor(colorFondo))

        binding.cardCategoria.setOnClickListener {
            onCategoriaClick(position, categoria.name)
        }
    }
}