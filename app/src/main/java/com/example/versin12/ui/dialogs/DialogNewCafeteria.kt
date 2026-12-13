package com.example.versin12.ui.dialogs

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.versin12.models.Cafeteria
import com.example.versin12.R
import com.example.versin12.databinding.DialogCafeteriaBinding
import kotlin.text.isEmpty

class DialogNewCafeteria(
    val onNewCafeteriaDialog: (Cafeteria) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val viewDialog = requireActivity().layoutInflater.inflate(R.layout.dialog_cafeteria, null)

        builder.setView(viewDialog)
            .setPositiveButton("Añadir") { dialog, _ ->
                val nuevaCafeteria = recoverDataLayout(viewDialog)
                if (nuevaCafeteria.name.isEmpty() ||
                    nuevaCafeteria.city.isEmpty() ||
                    nuevaCafeteria.category.isEmpty() ||
                    nuevaCafeteria.phone.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo está vacío", Toast.LENGTH_LONG).show()
                    dialog.cancel()
                } else {
                    onNewCafeteriaDialog(nuevaCafeteria)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        return builder.create()
    }

    private fun recoverDataLayout(view: View): Cafeteria {
        val binding = DialogCafeteriaBinding.bind(view)
        val url = binding.txtViewUrlImage.text.toString().trim().ifEmpty {
            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/45/A_small_cup_of_coffee.JPG/320px-A_small_cup_of_coffee.JPG"
        }
        return Cafeteria(
            binding.txtViewName.text.toString().trim(),
            binding.txtViewCity.text.toString().trim(),
            binding.txtViewCategory.text.toString().trim(),
            binding.txtViewPhone.text.toString().trim(),
            url
        )
    }
}