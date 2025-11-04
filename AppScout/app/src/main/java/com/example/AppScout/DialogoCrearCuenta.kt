package com.example.AppScout

import android.app.DatePickerDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.DialogFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import java.util.Calendar

class DialogoCrearCuenta : DialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dialogo_crear_cuenta, container, false)

        val correo = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_correo)
        val pass = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_pass)
        val nombre = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_nombre)
        val edad = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_edad)
        val fechaNacimiento = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_fecha_nacimiento)
        val region = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_region)
        val grupoScout = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_grupo_scout)
        val spinnerUnidad = view.findViewById<Spinner>(R.id.spinner_unidad)
        val fechaIngresoScout = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_fecha_ingreso_scout)
        val fechaIngresoUnidad = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.edittext_fecha_ingreso_unidad)
        val boton_enviar = view.findViewById<Button>(R.id.boton_crear_cuenta)

        // Limpia el campo nombre al abrir el diálogo
        nombre.setText("")

        // Opciones para el Spinner de unidad
        val opcionesUnidad = listOf("Manada", "Tropa", "Caminantes", "Clan")
        val adapter = ArrayAdapter(requireContext(), R.layout.spinner_selected_item, opcionesUnidad)
        adapter.setDropDownViewResource(R.layout.spinner_item)
        spinnerUnidad.adapter = adapter

        // Función para mostrar el calendario y poner la fecha en el campo
        fun mostrarCalendario(editText: com.google.android.material.textfield.TextInputEditText) {
            val calendario = Calendar.getInstance()
            val year = calendario.get(Calendar.YEAR)
            val month = calendario.get(Calendar.MONTH)
            val day = calendario.get(Calendar.DAY_OF_MONTH)
            val datePicker = DatePickerDialog(requireContext(), { _, y, m, d ->
                editText.setText("$d/${m + 1}/$y")
                // Si es fecha de nacimiento, calcula la edad
                if (editText.id == R.id.edittext_fecha_nacimiento) {
                    val hoy = Calendar.getInstance()
                    var edadCalculada = hoy.get(Calendar.YEAR) - y
                    if (hoy.get(Calendar.MONTH) < m || (hoy.get(Calendar.MONTH) == m && hoy.get(Calendar.DAY_OF_MONTH) < d)) {
                        edadCalculada--
                    }
                    edad.setText(edadCalculada.toString())
                }
            }, year, month, day)
            datePicker.show()
        }

        // Asigna el calendario a los campos de fecha
        fechaNacimiento.setOnClickListener { mostrarCalendario(fechaNacimiento) }
        fechaIngresoScout.setOnClickListener { mostrarCalendario(fechaIngresoScout) }
        fechaIngresoUnidad.setOnClickListener { mostrarCalendario(fechaIngresoUnidad) }

        boton_enviar.setOnClickListener {
            val unidadSeleccionada = spinnerUnidad.selectedItem.toString()
            val nombreIngresado = nombre.text.toString()
            Toast.makeText(requireContext(), "Nombre ingresado: $nombreIngresado", Toast.LENGTH_LONG).show()
            if (pass.text.toString() != "") {
                if (correo.text.toString() != "" && Patterns.EMAIL_ADDRESS.matcher(correo.text.toString()).matches()) {
                    if (nombreIngresado != "" && edad.text.toString() != "") {
                        crear_cuenta_firebase(
                            correo.text.toString(),
                            pass.text.toString(),
                            nombreIngresado,
                            edad.text.toString(),
                            fechaNacimiento.text.toString(),
                            region.text.toString(),
                            grupoScout.text.toString(),
                            unidadSeleccionada,
                            fechaIngresoScout.text.toString(),
                            fechaIngresoUnidad.text.toString()
                        )
                    } else {
                        Toast.makeText(requireContext(), "Nombre y edad requeridos.", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(requireContext(), "Formato de correo incorrecto.", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "Escriba la contraseña", Toast.LENGTH_LONG).show()
            }
        }

        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        return view
    }

    fun crear_cuenta_firebase(
        correo: String,
        pass: String,
        nombre: String,
        edad: String,
        fechaNacimiento: String,
        region: String,
        grupoScout: String,
        unidad: String,
        fechaIngresoScout: String,
        fechaIngresoUnidad: String
    ) {
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(correo, pass)
            .addOnCompleteListener { authTask ->
                if (authTask.isSuccessful) {
                    val userId = authTask.result.user?.uid
                    val db = Firebase.firestore
                    val edadLong = edad.toLongOrNull()
                    val datosUsuario = hashMapOf(
                        "correo" to correo,
                        "nombre" to nombre,
                        "edad" to edadLong,
                        "fechaNacimiento" to fechaNacimiento,
                        "region" to region,
                        "grupoScout" to grupoScout,
                        "unidad" to unidad,
                        "fechaIngresoScout" to fechaIngresoScout,
                        "fechaIngresoUnidad" to fechaIngresoUnidad,
                        "tipo" to "A",
                        "uid" to userId
                    )

                    if (userId != null) {
                        db.collection("user").document(userId).set(datosUsuario)
                            .addOnSuccessListener {
                                Toast.makeText(requireContext(), "Cuenta creada", Toast.LENGTH_LONG).show()
                                (activity as? MainActivity1)?.login_firebase(correo, pass)
                                dismiss()
                            }
                            .addOnFailureListener { firestoreException ->
                                Toast.makeText(
                                    requireContext(),
                                    "Cuenta creada, pero hubo un error al guardar el perfil: ${firestoreException.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                    } else {
                        Toast.makeText(requireContext(), "Error: UID de usuario no disponible.", Toast.LENGTH_LONG).show()
                    }
                } else {
                    val errorMessage = authTask.exception?.message ?: "Error desconocido al crear la cuenta."
                    Toast.makeText(requireContext(), "Error al crear la cuenta: $errorMessage", Toast.LENGTH_LONG).show()
                }
            }
    }
}