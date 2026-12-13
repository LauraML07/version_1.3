package com.example.versin12.ui.dialogs

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.versin12.R
import com.example.versin12.databinding.DialogRegistroBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.auth

class DialogRegistro : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.dialog_registro, null)
        val binding = DialogRegistroBinding.bind(view)

        builder.setView(view)
            .setPositiveButton("Registrar", null)
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        val dialog = builder.create()
        dialog.setOnShowListener {
            val btnPositivo = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            btnPositivo.setOnClickListener {
                val email = binding.etEmailRegistro.text.toString().trim()
                val pass = binding.etPassRegistro.text.toString().trim()
                val repeatPass = binding.etRepeatPassRegistro.text.toString().trim()

                if (email.isEmpty() || pass.isEmpty() || repeatPass.isEmpty() || pass != repeatPass) {
                    Toast.makeText(
                        requireContext(),
                        "Campos vacíos o contraseñas diferentes",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    registrarEnFirebase(email, pass) { ok, msg ->
                        if (isAdded) {
                            Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()
                            if (ok) dialog.dismiss()
                        }
                    }
                }
            }
        }
        return dialog
    }

    private fun registrarEnFirebase(
        email: String,
        pass: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val auth = Firebase.auth
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    user?.sendEmailVerification()
                        ?.addOnCompleteListener { taskVerif ->
                            val msg = if (taskVerif.isSuccessful) {
                                "Usuario registrado. Verifica tu correo antes de entrar"
                            } else {
                                "Usuario registrado. ${taskVerif.exception?.message}"
                            }
                            auth.signOut()
                            onResult(true, msg)
                        }
                } else {
                    val msg = try {
                        throw task.exception ?: Exception("Error desconocido")
                    } catch (e: FirebaseAuthUserCollisionException) {
                        "Ese usuario ya existe"
                    } catch (e: FirebaseAuthWeakPasswordException) {
                        "La contraseña es débil: ${e.reason}"
                    } catch (e: FirebaseAuthInvalidCredentialsException) {
                        "El correo proporcionado no es válido"
                    } catch (e: Exception) {
                        e.message.toString()
                    }
                    onResult(false, msg)
                }
            }
    }
}