package com.example.versin12.ui.dialogs

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DialogDeleteCafeteria(
    val pos: Int,
    val name: String,
    val onDeleteCafeteriaDialog: (Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        builder.setMessage("¿Deseas borrar la cafetería $name?")
            .setPositiveButton("Sí") { _, _ ->
                onDeleteCafeteriaDialog(pos)
            }
            .setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
        return builder.create()
    }
}