package com.example.AppScout.ui.CentroActividades

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.AppScout.databinding.CentroActividadesBinding
import androidx.navigation.fragment.findNavController
import com.example.AppScout.R

class CentroActividades : Fragment() {

    private var _binding: CentroActividadesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = CentroActividadesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.btnServicioSocial.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_servicio_social)
        }

        binding.btnVivenciaAireLibre.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_vivencia_aire_libre)
        }

        binding.btnDesarrolloPersonal.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_desarrollo_personal)
        }

        binding.btnVoluntariadoComunitario.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_servicio_social_opcional)
        }

        binding.btnAventurasAireLibre.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_vivencia_aire_libre_opcional)
        }

        binding.btnCrecimientoIndividual.setOnClickListener {
            findNavController().navigate(resId = R.id.action_centa_to_desarrollo_personal_opcional)
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

