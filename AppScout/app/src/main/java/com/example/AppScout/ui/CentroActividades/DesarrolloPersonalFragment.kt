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

class DesarrolloPersonalFragment : Fragment() {
    private val checkboxIds = listOf(
        R.id.checkbox_corporal_1,
        R.id.checkbox_corporal_2,
        R.id.checkbox_corporal_3,
        R.id.checkbox_corporal_4,
        R.id.checkbox_corporal_5,
        R.id.checkbox_corporal_6,
        R.id.checkbox_cultural_1,
        R.id.checkbox_cultural_2,
        R.id.checkbox_cultural_3,
        R.id.checkbox_cultural_4,
        R.id.checkbox_cultural_5,
        R.id.checkbox_cultural_6,
        R.id.checkbox_ocupacional_1,
        R.id.checkbox_ocupacional_2,
        R.id.checkbox_ocupacional_3,
        R.id.checkbox_ocupacional_4,
        R.id.checkbox_ocupacional_5,
        R.id.checkbox_ocupacional_6,
        R.id.checkbox_social_1,
        R.id.checkbox_social_2,
        R.id.checkbox_social_3,
        R.id.checkbox_social_4,
        R.id.checkbox_social_5,
        R.id.checkbox_social_6,
        R.id.checkbox_espiritual_1,
        R.id.checkbox_espiritual_2,
        R.id.checkbox_espiritual_3,
        R.id.checkbox_espiritual_4,
        R.id.checkbox_espiritual_5,
        R.id.checkbox_espiritual_6
    )
    private val PREFS_NAME = "desarrollo_personal_prefs"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_desarrollo_personal, container, false)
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