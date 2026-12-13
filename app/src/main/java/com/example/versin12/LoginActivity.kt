package com.example.versin12

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.versin12.databinding.ActivityLoginBinding
import com.example.versin12.dialogues.DialogRegistro
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.auth

class LoginActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE_USUARIO = "nombre_usuario"
        const val PREFS_NAME = "preferencias_caferuta"
    }

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Si ya está logueado en preferencias compartidas, entra directo a MainActivity
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (prefs.getBoolean("logueado", false) && Firebase.auth.currentUser != null) {
            irAMainActivity(prefs.getString("email", "") ?: "")
            return
        }

        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = Firebase.auth
        initEvent()
    }

    private fun initEvent() {
        binding.btnLogin.setOnClickListener {
            iniciarLogin()
        }

        binding.btnRegistrar.setOnClickListener {
            val dialog = DialogRegistro()
            dialog.show(supportFragmentManager, "RegistroFirebase")
        }

        binding.btnRecuperarPass.setOnClickListener {
            val email = binding.etUsuario.text.toString().trim()
            if (email.isNotEmpty()) {
                recuperarPassword(email) { ok, msg ->
                    Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
                    if (!ok) binding.etUsuario.setText("")
                }
            } else {
                Toast.makeText(
                    this,
                    "Escribe tu correo arriba para recuperar la contraseña",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun iniciarLogin() {
        val email = binding.etUsuario.text.toString().trim()
        val pass = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Tienes algún campo vacío", Toast.LENGTH_LONG).show()
            return
        }

        estaLogeado(email, pass) { ok, msg ->
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            if (ok) {
                val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                prefs.edit()
                    .putBoolean("logueado", true)
                    .putString("email", email)
                    .apply()

                irAMainActivity(email)
            }
        }
    }

    private fun estaLogeado(email: String, pass: String, onResult: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    if (user?.isEmailVerified == true) {
                        onResult(true, "Usuario logueado satisfactoriamente")
                    } else {
                        auth.signOut()
                        onResult(false, "Debes verificar tu correo antes de loguearte")
                    }
                } else {
                    val msg = try {
                        throw task.exception ?: Exception("Error desconocido")
                    } catch (e: FirebaseAuthInvalidUserException) {
                        "El usuario no existe o está deshabilitado"
                    } catch (e: FirebaseAuthInvalidCredentialsException) {
                        "Usuario o contraseña incorrectos"
                    } catch (e: Exception) {
                        e.message.toString()
                    }
                    onResult(false, msg)
                }
            }
    }

    private fun recuperarPassword(email: String, onResult: (Boolean, String) -> Unit) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, "Te hemos enviado un correo para restaurar la contraseña")
                } else {
                    val msg = try {
                        throw task.exception ?: Exception("Error inesperado")
                    } catch (e: FirebaseAuthInvalidCredentialsException) {
                        "El formato del correo es incorrecto"
                    } catch (e: Exception) {
                        e.message.toString()
                    }
                    onResult(false, msg)
                }
            }
    }

    private fun irAMainActivity(email: String) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra(EXTRA_NOMBRE_USUARIO, email)
        startActivity(intent)
        finish()
    }
}