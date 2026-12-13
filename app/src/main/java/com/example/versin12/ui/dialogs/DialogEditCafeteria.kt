package com.example.versin12.ui.dialogs

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.versin12.models.ArgumentsCafeteria
import com.example.versin12.models.Cafeteria
import com.example.versin12.R
import com.example.versin12.databinding.DialogCafeteriaBinding
import kotlin.text.isEmpty

class DialogEditCafeteria(
    val cafeteriaToUpdate: Cafeteria,
    val updateCafeteriaDialog: (Cafeteria) -> Unit
) : DialogFragment() {

    init {
        val args = Bundle().apply {
            putString(ArgumentsCafeteria.ARGUMENT_NAME, cafeteriaToUpdate.name)
            putString(ArgumentsCafeteria.ARGUMENT_CITY, cafeteriaToUpdate.city)
            putString(ArgumentsCafeteria.ARGUMENT_CATEGORY, cafeteriaToUpdate.category)
            putString(ArgumentsCafeteria.ARGUMENT_PHONE, cafeteriaToUpdate.phone)
            putString(ArgumentsCafeteria.ARGUMENT_IMAGE, cafeteriaToUpdate.image)
        }
        this.arguments = args
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val viewDialog = requireActivity().layoutInflater.inflate(R.layout.dialog_cafeteria, null)

        setValuesIntoDialog(viewDialog, this.arguments)

        builder.setView(viewDialog)
            .setPositiveButton("Aceptar") { dialog, _ ->
                val editada = recoverDataLayout(viewDialog)
                if (editada.name.isEmpty() ||
                    editada.city.isEmpty() ||
                    editada.category.isEmpty() ||
                    editada.phone.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo está vacío", Toast.LENGTH_LONG).show()
                    dialog.cancel()
                } else {
                    updateCafeteriaDialog(editada)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        return builder.create()
    }

    private fun setValuesIntoDialog(view: View, arguments: Bundle?) {
        val binding = DialogCafeteriaBinding.bind(view)
        binding.tvTituloDialogo.text = "Editar Cafetería"
        if (arguments != null) {
            binding.txtViewName.setText(arguments.getString(ArgumentsCafeteria.ARGUMENT_NAME))
            binding.txtViewCity.setText(arguments.getString(ArgumentsCafeteria.ARGUMENT_CITY))
            binding.txtViewCategory.setText(arguments.getString(ArgumentsCafeteria.ARGUMENT_CATEGORY))
            binding.txtViewPhone.setText(arguments.getString(ArgumentsCafeteria.ARGUMENT_PHONE))
            binding.txtViewUrlImage.setText(arguments.getString(ArgumentsCafeteria.ARGUMENT_IMAGE))
        }
    }

    private fun recoverDataLayout(view: View): Cafeteria {
        val binding = DialogCafeteriaBinding.bind(view)
        return Cafeteria(
            binding.txtViewName.text.toString().trim(),
            binding.txtViewCity.text.toString().trim(),
            binding.txtViewCategory.text.toString().trim(),
            binding.txtViewPhone.text.toString().trim(),
            binding.txtViewUrlImage.text.toString().trim()
        )
    }
}