package com.example.AppScout.ui.CentroActividades

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.fragment.app.Fragment
import com.example.AppScout.R
import androidx.navigation.fragment.findNavController

class ServicioSocialFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_religion_1,
        R.id.checkbox_religion_2,
        R.id.checkbox_religion_3,
        R.id.checkbox_religion_4,
        R.id.checkbox_religion_5,
        R.id.checkbox_religion_6,
        R.id.checkbox_familia_1,
        R.id.checkbox_familia_2,
        R.id.checkbox_familia_3,
        R.id.checkbox_familia_4,
        R.id.checkbox_familia_5,
        R.id.checkbox_familia_6,
        R.id.checkbox_comunidad_1,
        R.id.checkbox_comunidad_2,
        R.id.checkbox_comunidad_3,
        R.id.checkbox_comunidad_4,
        R.id.checkbox_comunidad_5,
        R.id.checkbox_comunidad_6,
        R.id.checkbox_escuela_1,
        R.id.checkbox_escuela_2,
        R.id.checkbox_escuela_3,
        R.id.checkbox_escuela_4,
        R.id.checkbox_escuela_5,
        R.id.checkbox_escuela_6,
        R.id.checkbox_identidad_1,
        R.id.checkbox_identidad_2,
        R.id.checkbox_identidad_3,
        R.id.checkbox_identidad_4,
        R.id.checkbox_identidad_5,
        R.id.checkbox_identidad_6
    )
    private val PREFS_NAME = "servicio_social_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_servicio_social, container, false)
        val prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        // Restore checkbox states
        for (id in checkboxIds) {
            val cb = view.findViewById<CheckBox>(id)
            cb?.isChecked = prefs.getBoolean(id.toString(), false)
        }

        // Confirmar button logic
        view.findViewById<View>(R.id.btn_confirmar)?.setOnClickListener {
            val editor = prefs.edit()
            for (id in checkboxIds) {
                val cb = view.findViewById<CheckBox>(id)
                editor.putBoolean(id.toString(), cb?.isChecked == true)
            }
            editor.apply()
            findNavController().popBackStack() // Go back to Centro de actividades
        }
        return view
    }
} 