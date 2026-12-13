package com.example.versin12.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.versin12.R
import com.example.versin12.models.Categoria

class AdapterCategoria(
    var listCategorias: List<Categoria>,
    val onCategoriaClick: (String) -> Unit
) : RecyclerView.Adapter<ViewHCategoria>() {

    private var posicionSeleccionada = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHCategoria {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHCategoria(
            layoutInflater.inflate(R.layout.item_categoria, parent, false)
        ) { pos, nombre ->
            val anterior = posicionSeleccionada
            posicionSeleccionada = pos
            notifyItemChanged(anterior)
            notifyItemChanged(posicionSeleccionada)
            onCategoriaClick(nombre)
        }
    }

    override fun onBindViewHolder(holder: ViewHCategoria, position: Int) {
        holder.renderize(listCategorias[position], position, position == posicionSeleccionada)
    }

    override fun getItemCount(): Int = listCategorias.size
}