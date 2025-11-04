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

class ServicioSocialOpcionalFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_religion_1_opc,
        R.id.checkbox_religion_2_opc,
        R.id.checkbox_religion_3_opc,
        R.id.checkbox_religion_4_opc,
        R.id.checkbox_religion_5_opc,
        R.id.checkbox_religion_6_opc,
        R.id.checkbox_familia_1_opc,
        R.id.checkbox_familia_2_opc,
        R.id.checkbox_familia_3_opc,
        R.id.checkbox_familia_4_opc,
        R.id.checkbox_familia_5_opc,
        R.id.checkbox_familia_6_opc,
        R.id.checkbox_comunidad_1_opc,
        R.id.checkbox_comunidad_2_opc,
        R.id.checkbox_comunidad_3_opc,
        R.id.checkbox_comunidad_4_opc,
        R.id.checkbox_comunidad_5_opc,
        R.id.checkbox_comunidad_6_opc,
        R.id.checkbox_escuela_1_opc,
        R.id.checkbox_escuela_2_opc,
        R.id.checkbox_escuela_3_opc,
        R.id.checkbox_escuela_4_opc,
        R.id.checkbox_escuela_5_opc,
        R.id.checkbox_escuela_6_opc,
        R.id.checkbox_identidad_1_opc,
        R.id.checkbox_identidad_2_opc,
        R.id.checkbox_identidad_3_opc,
        R.id.checkbox_identidad_4_opc,
        R.id.checkbox_identidad_5_opc,
        R.id.checkbox_identidad_6_opc
    )
    private val PREFS_NAME = "servicio_social_opcional_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_servicio_social_opcional, container, false)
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