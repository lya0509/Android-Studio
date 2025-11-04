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

class VivenciaAireLibreFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_campismo_1,
        R.id.checkbox_campismo_2,
        R.id.checkbox_campismo_3,
        R.id.checkbox_campismo_4,
        R.id.checkbox_campismo_5,
        R.id.checkbox_campismo_6,
        R.id.checkbox_pionerismo_1,
        R.id.checkbox_pionerismo_2,
        R.id.checkbox_pionerismo_3,
        R.id.checkbox_pionerismo_4,
        R.id.checkbox_pionerismo_5,
        R.id.checkbox_pionerismo_6,
        R.id.checkbox_especialidades_1,
        R.id.checkbox_especialidades_2,
        R.id.checkbox_especialidades_3,
        R.id.checkbox_especialidades_4,
        R.id.checkbox_especialidades_5,
        R.id.checkbox_especialidades_6,
        R.id.checkbox_exploracion_1,
        R.id.checkbox_exploracion_2,
        R.id.checkbox_exploracion_3,
        R.id.checkbox_exploracion_4,
        R.id.checkbox_exploracion_5,
        R.id.checkbox_exploracion_6,
        R.id.checkbox_ley_1,
        R.id.checkbox_ley_2,
        R.id.checkbox_ley_3,
        R.id.checkbox_ley_4,
        R.id.checkbox_ley_5,
        R.id.checkbox_ley_6,
        R.id.checkbox_conservacion_1,
        R.id.checkbox_conservacion_2,
        R.id.checkbox_conservacion_3,
        R.id.checkbox_conservacion_4,
        R.id.checkbox_conservacion_5,
        R.id.checkbox_conservacion_6
    )
    private val PREFS_NAME = "vivencia_aire_libre_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_vivencia_aire_libre, container, false)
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