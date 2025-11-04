package com.example.AppScout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class UsuarioB : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.usuariob, container, false)
        view.findViewById<TextView>(R.id.textViewUsuarioB).text = "usuarioB"
        return view
    }
}