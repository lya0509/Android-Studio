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

class DesarrolloPersonalOpcionalFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_corporal_1_opc,
        R.id.checkbox_corporal_2_opc,
        R.id.checkbox_corporal_3_opc,
        R.id.checkbox_corporal_4_opc,
        R.id.checkbox_corporal_5_opc,
        R.id.checkbox_corporal_6_opc,
        R.id.checkbox_cultural_1_opc,
        R.id.checkbox_cultural_2_opc,
        R.id.checkbox_cultural_3_opc,
        R.id.checkbox_cultural_4_opc,
        R.id.checkbox_cultural_5_opc,
        R.id.checkbox_cultural_6_opc,
        R.id.checkbox_ocupacional_1_opc,
        R.id.checkbox_ocupacional_2_opc,
        R.id.checkbox_ocupacional_3_opc,
        R.id.checkbox_ocupacional_4_opc,
        R.id.checkbox_ocupacional_5_opc,
        R.id.checkbox_ocupacional_6_opc,
        R.id.checkbox_social_1_opc,
        R.id.checkbox_social_2_opc,
        R.id.checkbox_social_3_opc,
        R.id.checkbox_social_4_opc,
        R.id.checkbox_social_5_opc,
        R.id.checkbox_social_6_opc,
        R.id.checkbox_espiritual_1_opc,
        R.id.checkbox_espiritual_2_opc,
        R.id.checkbox_espiritual_3_opc,
        R.id.checkbox_espiritual_4_opc,
        R.id.checkbox_espiritual_5_opc,
        R.id.checkbox_espiritual_6_opc,
        R.id.checkbox_liderazgo_1_opc,
        R.id.checkbox_liderazgo_2_opc,
        R.id.checkbox_liderazgo_3_opc,
        R.id.checkbox_liderazgo_4_opc,
        R.id.checkbox_liderazgo_5_opc,
        R.id.checkbox_liderazgo_6_opc
    )
    private val PREFS_NAME = "desarrollo_personal_opcional_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_desarrollo_personal_opcional, container, false)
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