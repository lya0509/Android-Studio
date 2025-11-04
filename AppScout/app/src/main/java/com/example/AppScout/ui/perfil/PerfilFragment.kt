package com.example.AppScout.ui.perfil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.AppScout.databinding.PerfilBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class PerfilFragment : Fragment() {

    private var _binding: PerfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = PerfilBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val userId = FirebaseAuth.getInstance().currentUser?.uid
        val userEmail = FirebaseAuth.getInstance().currentUser?.email
        if (userId != null) {
            Firebase.firestore.collection("user").document(userId).get()
                .addOnSuccessListener { doc ->
                    binding.textNombre.text = doc.getString("nombre") ?: binding.textNombre.text
                    binding.textCorreo.text = userEmail ?: binding.textCorreo.text
                    binding.textGrupo.text = doc.getString("grupoScout") ?: binding.textGrupo.text
                    binding.textUnidad.text = doc.getString("unidad") ?: binding.textUnidad.text
                    binding.textFechaNacimiento.text = doc.getString("fechaNacimiento") ?: binding.textFechaNacimiento.text
                    binding.textFechaIngresoScout.text = doc.getString("fechaIngresoScout") ?: binding.textFechaIngresoScout.text
                    binding.textFechaIngresoUnidad.text = doc.getString("fechaIngresoUnidad") ?: binding.textFechaIngresoUnidad.text
                    binding.textFechaPromesa.text = doc.getString("fechaPromesa") ?: binding.textFechaPromesa.text
                }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}