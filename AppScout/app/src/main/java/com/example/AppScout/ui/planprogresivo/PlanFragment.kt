package com.example.AppScout.ui.planprogresivo

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.AppScout.R

class PlanFragment : Fragment() {

    companion object {
        private const val PREFS_PRECURSOR = "PrecursorProgress"
        private const val PREFS_EXPEDICIONARIO = "ExpedicionarioProgress"
        private const val PREFS_DESCUBRIDOR = "DescubridorProgress"
        private const val PREFS_FUNDADOR = "FundadorProgress"
        private const val PREFS_ROVER_CIUDADANO = "RoverCiudadanoProgress"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val planViewModel = ViewModelProvider(this).get(PlanViewModel::class.java)
        val root: View = inflater.inflate(R.layout.plan_progresivo, container, false)

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners(view)
        updateProgressBars(view)
    }

    override fun onResume() {
        super.onResume()
        // Actualizar progreso cuando se regrese al fragmento
        view?.let { updateProgressBars(it) }
    }

    private fun updateProgressBars(view: View) {
        // Progreso Precursor
        val progressBarPrecursor = view.findViewById<android.widget.ProgressBar>(R.id.progressBarPrecursor)
        val textProgresoPrecursor = view.findViewById<android.widget.TextView>(R.id.textProgresoPrecursor)
        val progresoPrecursor = calculatePrecursorProgress()
        progressBarPrecursor.progress = progresoPrecursor
        textProgresoPrecursor.text = "$progresoPrecursor%"

        // Progreso Expedicionario
        val progressBarExpedicionario = view.findViewById<android.widget.ProgressBar>(R.id.progressBarExpedicionario)
        val textProgresoExpedicionario = view.findViewById<android.widget.TextView>(R.id.textProgresoExpedicionario)
        val progresoExpedicionario = calculateExpedicionarioProgress()
        progressBarExpedicionario.progress = progresoExpedicionario
        textProgresoExpedicionario.text = "$progresoExpedicionario%"

        // Progreso Descubridor
        val progressBarDescubridor = view.findViewById<android.widget.ProgressBar>(R.id.progressBarDescubridor)
        val textProgresoDescubridor = view.findViewById<android.widget.TextView>(R.id.textProgresoDescubridor)
        val progresoDescubridor = calculateDescubridorProgress()
        progressBarDescubridor.progress = progresoDescubridor
        textProgresoDescubridor.text = "$progresoDescubridor%"

        // Progreso Fundador
        val progressBarFundador = view.findViewById<android.widget.ProgressBar>(R.id.progressBarFundador)
        val textProgresoFundador = view.findViewById<android.widget.TextView>(R.id.textProgresoFundador)
        val progresoFundador = calculateFundadorProgress()
        progressBarFundador.progress = progresoFundador
        textProgresoFundador.text = "$progresoFundador%"

        // Progreso Rover Ciudadano
        val progressBarRoverCiudadano = view.findViewById<android.widget.ProgressBar>(R.id.progressBarRoverCiudadano)
        val textProgresoRoverCiudadano = view.findViewById<android.widget.TextView>(R.id.textProgresoRoverCiudadano)
        val progresoRoverCiudadano = calculateRoverCiudadanoProgress()
        progressBarRoverCiudadano.progress = progresoRoverCiudadano
        textProgresoRoverCiudadano.text = "$progresoRoverCiudadano%"
    }

    private fun calculatePrecursorProgress(): Int {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_PRECURSOR, Context.MODE_PRIVATE)
        
        // Contar checkboxes marcados
        var checkedCount = 0
        for (i in 1..9) {
            val key = "checkbox_$i"
            if (sharedPref.getBoolean(key, false)) {
                checkedCount++
            }
        }
        
        // Verificar seekbar de noches
        val nochesProgress = sharedPref.getInt("seekbar_noche", 0)
        val nochesCompleted = if (nochesProgress > 0) 1 else 0
        
        val total = 10 // 9 checkboxes + 1 seekbar
        val completed = checkedCount + nochesCompleted
        
        return if (total > 0) (completed * 100) / total else 0
    }

    private fun calculateExpedicionarioProgress(): Int {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_EXPEDICIONARIO, Context.MODE_PRIVATE)
        
        // Contar checkboxes marcados
        var checkedCount = 0
        val checkboxKeys = listOf(
            "checkbox_bronce", "checkbox_plata", "checkbox_distrital", 
            "checkbox_regional", "checkbox_nacional", "checkbox_horqueta",
            "checkbox_nivel_bronce1", "checkbox_nivel_bronce2"
        )
        
        checkboxKeys.forEach { key ->
            if (sharedPref.getBoolean(key, false)) {
                checkedCount++
            }
        }
        
        // Verificar seekbars
        val campamentoProgress = sharedPref.getInt("seekbar_campamento", 0)
        val peregrinajeProgress = sharedPref.getInt("seekbar_peregrinaje", 0)
        val proyectoServicioProgress = sharedPref.getInt("seekbar_proyecto_servicio", 0)
        val nochesProgress = sharedPref.getInt("seekbar_noche", 0)
        
        val seekbarsCompleted = (if (campamentoProgress > 0) 1 else 0) +
                              (if (peregrinajeProgress > 0) 1 else 0) +
                              (if (proyectoServicioProgress > 0) 1 else 0) +
                              (if (nochesProgress > 0) 1 else 0)
        
        val total = checkboxKeys.size + 4 // 8 checkboxes + 4 seekbars
        val completed = checkedCount + seekbarsCompleted
        
        return if (total > 0) (completed * 100) / total else 0
    }

    private fun calculateDescubridorProgress(): Int {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_DESCUBRIDOR, Context.MODE_PRIVATE)
        
        // Contar checkboxes marcados
        var checkedCount = 0
        val checkboxKeys = listOf(
            "checkbox_bronce", "checkbox_plata", "checkbox_distrital", 
            "checkbox_regional", "checkbox_nacional", "checkbox_horqueta",
            "checkbox_nivel_bronce1", "checkbox_nivel_bronce2"
        )
        
        checkboxKeys.forEach { key ->
            if (sharedPref.getBoolean(key, false)) {
                checkedCount++
            }
        }
        
        // Verificar seekbars
        val campamentoProgress = sharedPref.getInt("seekbar_campamento", 0)
        val peregrinajeProgress = sharedPref.getInt("seekbar_peregrinaje", 0)
        val proyectoServicioProgress = sharedPref.getInt("seekbar_proyecto_servicio", 0)
        val nochesProgress = sharedPref.getInt("seekbar_noche", 0)
        
        val seekbarsCompleted = (if (campamentoProgress > 0) 1 else 0) +
                              (if (peregrinajeProgress > 0) 1 else 0) +
                              (if (proyectoServicioProgress > 0) 1 else 0) +
                              (if (nochesProgress > 0) 1 else 0)
        
        val total = checkboxKeys.size + 4 // 8 checkboxes + 4 seekbars
        val completed = checkedCount + seekbarsCompleted
        
        return if (total > 0) (completed * 100) / total else 0
    }

    private fun calculateFundadorProgress(): Int {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_FUNDADOR, Context.MODE_PRIVATE)
        
        // Contar checkboxes marcados
        var checkedCount = 0
        val checkboxKeys = listOf(
            "checkbox_bronce", "checkbox_plata", "checkbox_distrital", 
            "checkbox_regional", "checkbox_nacional", "checkbox_horqueta",
            "checkbox_nivel_bronce1", "checkbox_nivel_bronce2"
        )
        
        checkboxKeys.forEach { key ->
            if (sharedPref.getBoolean(key, false)) {
                checkedCount++
            }
        }
        
        // Verificar seekbars
        val campamentoProgress = sharedPref.getInt("seekbar_campamento", 0)
        val peregrinajeProgress = sharedPref.getInt("seekbar_peregrinaje", 0)
        val proyectoServicioProgress = sharedPref.getInt("seekbar_proyecto_servicio", 0)
        val nochesProgress = sharedPref.getInt("seekbar_noche", 0)
        
        val seekbarsCompleted = (if (campamentoProgress > 0) 1 else 0) +
                              (if (peregrinajeProgress > 0) 1 else 0) +
                              (if (proyectoServicioProgress > 0) 1 else 0) +
                              (if (nochesProgress > 0) 1 else 0)
        
        val total = checkboxKeys.size + 4 // 8 checkboxes + 4 seekbars
        val completed = checkedCount + seekbarsCompleted
        
        return if (total > 0) (completed * 100) / total else 0
    }

    private fun calculateRoverCiudadanoProgress(): Int {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_ROVER_CIUDADANO, Context.MODE_PRIVATE)
        
        // Contar checkboxes marcados
        var checkedCount = 0
        val checkboxKeys = listOf(
            "checkbox_bronce", "checkbox_plata", "checkbox_distrital", 
            "checkbox_regional", "checkbox_nacional", "checkbox_horqueta",
            "checkbox_nivel_bronce1", "checkbox_nivel_bronce2"
        )
        
        checkboxKeys.forEach { key ->
            if (sharedPref.getBoolean(key, false)) {
                checkedCount++
            }
        }
        
        // Verificar seekbars
        val campamentoProgress = sharedPref.getInt("seekbar_campamento", 0)
        val peregrinajeProgress = sharedPref.getInt("seekbar_peregrinaje", 0)
        val proyectoServicioProgress = sharedPref.getInt("seekbar_proyecto_servicio", 0)
        val nochesProgress = sharedPref.getInt("seekbar_noche", 0)
        
        val seekbarsCompleted = (if (campamentoProgress > 0) 1 else 0) +
                              (if (peregrinajeProgress > 0) 1 else 0) +
                              (if (proyectoServicioProgress > 0) 1 else 0) +
                              (if (nochesProgress > 0) 1 else 0)
        
        val total = checkboxKeys.size + 4 // 8 checkboxes + 4 seekbars
        val completed = checkedCount + seekbarsCompleted
        
        return if (total > 0) (completed * 100) / total else 0
    }

    private fun setupClickListeners(view: View) {
        // Click listener para el cuadro de Precursor
        val cuadroPrecursor = view.findViewById<View>(R.id.cuadroPrecursor)
        cuadroPrecursor.setOnClickListener {
            findNavController().navigate(R.id.action_planFragment_to_precursorFragment)
        }

        // Click listener para el cuadro de Expedicionario
        val cuadroExpedicionario = view.findViewById<View>(R.id.cuadroExpedicionario)
        cuadroExpedicionario.setOnClickListener {
            findNavController().navigate(R.id.action_planFragment_to_expedicionarioFragment)
        }

        // Click listener para el cuadro de Descubridor
        val cuadroDescubridor = view.findViewById<View>(R.id.cuadroDescubridor)
        cuadroDescubridor.setOnClickListener {
            findNavController().navigate(R.id.action_planFragment_to_descubridorFragment)
        }

        // Click listener para el cuadro de Fundador
        val cuadroFundador = view.findViewById<View>(R.id.cuadroFundador)
        cuadroFundador.setOnClickListener {
            findNavController().navigate(R.id.action_planFragment_to_fundadorFragment)
        }

        // Click listener para el cuadro de Rover Ciudadano
        val cuadroRoverCiudadano = view.findViewById<View>(R.id.cuadroRoverCiudadano)
        cuadroRoverCiudadano.setOnClickListener {
            findNavController().navigate(R.id.action_planFragment_to_roverCiudadanoFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}