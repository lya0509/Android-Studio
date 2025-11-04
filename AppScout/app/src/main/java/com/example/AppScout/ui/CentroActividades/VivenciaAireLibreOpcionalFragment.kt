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

class VivenciaAireLibreOpcionalFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_campismo_1_opc,
        R.id.checkbox_campismo_2_opc,
        R.id.checkbox_campismo_3_opc,
        R.id.checkbox_campismo_4_opc,
        R.id.checkbox_campismo_5_opc,
        R.id.checkbox_campismo_6_opc,
        R.id.checkbox_pionerismo_1_opc,
        R.id.checkbox_pionerismo_2_opc,
        R.id.checkbox_pionerismo_3_opc,
        R.id.checkbox_pionerismo_4_opc,
        R.id.checkbox_pionerismo_5_opc,
        R.id.checkbox_pionerismo_6_opc,
        R.id.checkbox_especialidades_1_opc,
        R.id.checkbox_especialidades_2_opc,
        R.id.checkbox_especialidades_3_opc,
        R.id.checkbox_especialidades_4_opc,
        R.id.checkbox_especialidades_5_opc,
        R.id.checkbox_especialidades_6_opc,
        R.id.checkbox_exploracion_1_opc,
        R.id.checkbox_exploracion_2_opc,
        R.id.checkbox_exploracion_3_opc,
        R.id.checkbox_exploracion_4_opc,
        R.id.checkbox_exploracion_5_opc,
        R.id.checkbox_exploracion_6_opc,
        R.id.checkbox_ley_1_opc,
        R.id.checkbox_ley_2_opc,
        R.id.checkbox_ley_3_opc,
        R.id.checkbox_ley_4_opc,
        R.id.checkbox_ley_5_opc,
        R.id.checkbox_ley_6_opc,
        R.id.checkbox_conservacion_1_opc,
        R.id.checkbox_conservacion_2_opc,
        R.id.checkbox_conservacion_3_opc,
        R.id.checkbox_conservacion_4_opc,
        R.id.checkbox_conservacion_5_opc,
        R.id.checkbox_conservacion_6_opc
    )
    private val PREFS_NAME = "vivencia_aire_libre_opcional_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_vivencia_aire_libre_opcional, container, false)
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