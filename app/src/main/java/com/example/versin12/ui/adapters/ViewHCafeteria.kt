package com.example.versin12.ui.adapters

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.versin12.R
import com.example.versin12.databinding.ItemCafeteriaBinding
import com.example.versin12.models.Cafeteria

class ViewHCafeteria(
    view: View,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit,
    var detailOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(view) {

    val binding = ItemCafeteriaBinding.bind(view)

    fun renderize(cafeteria: Cafeteria) {
        binding.txtviewName.text = cafeteria.name
        binding.txtviewCity.text = cafeteria.city
        binding.txtviewCategory.text = cafeteria.category
        binding.txtviewPhone.text = cafeteria.phone

        Glide.with(itemView.context)
            .load(cafeteria.image)
            .placeholder(R.drawable.ic_menu_gallery)
            .error(R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(binding.ivCafeteria)

        setOnClickListener()
    }

    private fun setOnClickListener() {
        itemView.setOnClickListener {
            if (adapterPosition != RecyclerView.NO_POSITION) {
                detailOnClick(adapterPosition)
            }
        }
        binding.btnEdit.setOnClickListener {
            if (adapterPosition != RecyclerView.NO_POSITION) {
                updateOnClick(adapterPosition)
            }
        }
        binding.btnDelete.setOnClickListener {
            if (adapterPosition != RecyclerView.NO_POSITION) {
                deleteOnClick(adapterPosition)
            }
        }
    }
}