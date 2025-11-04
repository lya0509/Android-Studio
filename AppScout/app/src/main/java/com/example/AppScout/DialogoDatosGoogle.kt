package com.example.AppScout

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.DialogFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class DialogoDatosGoogle : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dialogo_crear_cuenta, container, false)

        val correo = view.findViewById<TextInputEditText>(R.id.edittext_correo)
        val pass = view.findViewById<TextInputEditText>(R.id.edittext_pass)
        val passLabel = view.findViewById<TextView>(R.id.textView)
        val passLayout = pass.parent.parent as View
        // Mostrar campo de contraseña y su label
        pass.visibility = View.VISIBLE
        passLayout.visibility = View.VISIBLE
        // passLabel?.visibility = View.VISIBLE

        val nombre = view.findViewById<TextInputEditText>(R.id.edittext_nombre)
        val edad = view.findViewById<TextInputEditText>(R.id.edittext_edad)
        val fechaNacimiento = view.findViewById<TextInputEditText>(R.id.edittext_fecha_nacimiento)
        val region = view.findViewById<TextInputEditText>(R.id.edittext_region)
        val grupoScout = view.findViewById<TextInputEditText>(R.id.edittext_grupo_scout)
        val spinnerUnidad = view.findViewById<Spinner>(R.id.spinner_unidad)
        val fechaIngresoScout = view.findViewById<TextInputEditText>(R.id.edittext_fecha_ingreso_scout)
        val fechaIngresoUnidad = view.findViewById<TextInputEditText>(R.id.edittext_fecha_ingreso_unidad)
        val boton_enviar = view.findViewById<Button>(R.id.boton_crear_cuenta)

        // Opciones para el Spinner de unidad
        val opcionesUnidad = listOf("Manada", "Tropa", "Caminantes", "Clan")
        val adapterUnidad = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, opcionesUnidad)
        adapterUnidad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerUnidad.adapter = adapterUnidad

        // Fecha de nacimiento y edad
        fechaNacimiento.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(requireContext(), { _, year, month, dayOfMonth ->
                val fecha = "$dayOfMonth/${month+1}/$year"
                fechaNacimiento.setText(fecha)
                val edadCalculada = calendar.get(Calendar.YEAR) - year
                edad.setText(edadCalculada.toString())
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            datePicker.show()
        }

        // Fecha ingreso scout
        fechaIngresoScout.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(requireContext(), { _, year, month, dayOfMonth ->
                val fecha = "$dayOfMonth/${month+1}/$year"
                fechaIngresoScout.setText(fecha)
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            datePicker.show()
        }

        // Fecha ingreso unidad
        fechaIngresoUnidad.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(requireContext(), { _, year, month, dayOfMonth ->
                val fecha = "$dayOfMonth/${month+1}/$year"
                fechaIngresoUnidad.setText(fecha)
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            datePicker.show()
        }

        boton_enviar.setOnClickListener {
            val nombreStr = nombre.text.toString()
            val correoStr = correo.text.toString()
            val edadStr = edad.text.toString()
            val fechaNacStr = fechaNacimiento.text.toString()
            val regionStr = region.text.toString()
            val grupoStr = grupoScout.text.toString()
            val unidadStr = spinnerUnidad.selectedItem.toString()
            val fechaScoutStr = fechaIngresoScout.text.toString()
            val fechaUnidadStr = fechaIngresoUnidad.text.toString()

            if (nombreStr.isEmpty() || correoStr.isEmpty() || edadStr.isEmpty() || fechaNacStr.isEmpty() || regionStr.isEmpty() || grupoStr.isEmpty() || unidadStr.isEmpty() || fechaScoutStr.isEmpty() || fechaUnidadStr.isEmpty()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val db = Firebase.firestore
            val datosUsuario = hashMapOf(
                "uid" to FirebaseAuth.getInstance().currentUser?.uid,
                "correo" to correoStr,
                "nombre" to nombreStr,
                "edad" to edadStr,
                "fechaNacimiento" to fechaNacStr,
                "region" to regionStr,
                "grupoScout" to grupoStr,
                "unidad" to unidadStr,
                "fechaIngresoScout" to fechaScoutStr,
                "fechaIngresoUnidad" to fechaUnidadStr
            )
            db.collection("user").document(FirebaseAuth.getInstance().currentUser?.uid ?: "").set(datosUsuario)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Datos guardados correctamente", Toast.LENGTH_LONG).show()
                    dismiss()
                    // Redirigir a MainActivity
                    activity?.let {
                        val intent = Intent(it, MainActivity::class.java)
                        intent.putExtra("Correo", correoStr)
                        intent.putExtra("Proveedor", "Google")
                        it.startActivity(intent)
                        it.finish()
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(requireContext(), "Error al guardar datos", Toast.LENGTH_LONG).show()
                }
        }

        return view
    }
}
